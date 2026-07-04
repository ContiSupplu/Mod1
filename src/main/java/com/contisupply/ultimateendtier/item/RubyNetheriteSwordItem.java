package com.contisupply.ultimateendtier.item;

import com.contisupply.ultimateendtier.config.ModConfig;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

/**
 * Ruby Netherite Sword.
 *
 * ABILITY - "Ender Blink" (proposed, since the request left it open):
 * right-clicking teleports the player up to blink_distance blocks in the
 * direction they are looking, chorus-fruit style but aimed. It cannot pass
 * through walls (a raycast finds the first obstruction) and it never leaves
 * the player inside a block (we walk back along the ray until both the feet
 * and head positions are collision-free). Each blink costs durability and
 * starts an item cooldown; accumulated fall damage is cleared so blinking is
 * also an escape tool.
 *
 * HOW IT WORKS: Item#use is called on right-click. All logic runs server-side
 * (!world.isClient); the client just gets the success result for the hand
 * swing. The attack damage itself is plain attribute modifiers passed in via
 * Item.Settings (see ModItems) - only the ability lives in this class.
 */
public class RubyNetheriteSwordItem extends SwordItem {

	public RubyNetheriteSwordItem(ToolMaterial material, Settings settings) {
		super(material, settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
		ItemStack stack = user.getStackInHand(hand);
		if (world.isClient) {
			// Server decides whether the blink happens; client just swings.
			return TypedActionResult.success(stack);
		}

		ModConfig.RubyNetheriteSword cfg = ModConfig.get().rubyNetheriteSword;

		Vec3d start = user.getEyePos();
		Vec3d look = user.getRotationVec(1.0F);

		// Raycast so the blink stops at the first wall instead of passing through it.
		HitResult hit = user.raycast(cfg.blinkDistance, 1.0F, false);
		double maxDistance = hit.getType() == HitResult.Type.MISS
				? cfg.blinkDistance
				: Math.max(0.0, hit.getPos().distanceTo(start) - 0.5);

		// Walk back along the ray until there is room for the player
		// (feet block and head block both free of collision).
		Vec3d destination = null;
		for (double d = maxDistance; d >= 1.5; d -= 0.5) {
			Vec3d candidate = start.add(look.multiply(d));
			BlockPos feet = BlockPos.ofFloored(candidate.x, candidate.y, candidate.z);
			BlockPos head = feet.up();
			BlockState feetState = world.getBlockState(feet);
			BlockState headState = world.getBlockState(head);
			if (feetState.getCollisionShape(world, feet).isEmpty()
					&& headState.getCollisionShape(world, head).isEmpty()) {
				destination = candidate;
				break;
			}
		}

		if (destination == null) {
			// Nowhere safe to go (e.g. face pressed against a wall) - no cost, no cooldown.
			return TypedActionResult.pass(stack);
		}

		// Departure effects.
		if (world instanceof ServerWorld serverWorld) {
			serverWorld.spawnParticles(ParticleTypes.PORTAL,
					user.getX(), user.getY() + 1.0, user.getZ(),
					40, 0.5, 1.0, 0.5, 0.1);
		}
		world.playSound(null, user.getX(), user.getY(), user.getZ(),
				SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0F, 1.0F);

		user.requestTeleport(destination.x, destination.y, destination.z);
		user.onLanding(); // don't carry fall damage through the blink

		// Arrival effects.
		if (world instanceof ServerWorld serverWorld) {
			serverWorld.spawnParticles(ParticleTypes.REVERSE_PORTAL,
					destination.x, destination.y + 1.0, destination.z,
					40, 0.5, 1.0, 0.5, 0.1);
		}
		world.playSound(null, destination.x, destination.y, destination.z,
				SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0F, 1.0F);

		stack.damage(cfg.blinkDurabilityCost, user,
				hand == Hand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
		user.getItemCooldownManager().set(this, cfg.blinkCooldownTicks);

		return TypedActionResult.success(stack);
	}

	@Override
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
		tooltip.add(Text.translatable("item.ultimate_end_tier.ruby_netherite_sword.tooltip")
				.formatted(Formatting.LIGHT_PURPLE));
		super.appendTooltip(stack, context, tooltip, type);
	}
}
