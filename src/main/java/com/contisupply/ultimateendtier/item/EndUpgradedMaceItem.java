package com.contisupply.ultimateendtier.item;

import com.contisupply.ultimateendtier.config.ModConfig;
import com.contisupply.ultimateendtier.registry.ModItems;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

/**
 * End-Forged Mace ("End-Upgraded Mace").
 *
 * Extends the vanilla 1.21 MaceItem, so the whole fall-distance smash mechanic
 * (scaling bonus damage, fall damage negation, AoE knockback, Density/Breach/
 * Wind Burst enchantments) is inherited unchanged.
 *
 * END-TIER ENHANCEMENT - "Void Shockwave": when a smash attack lands (the same
 * condition the vanilla mace uses: fall distance > 1.5 blocks and not gliding),
 * an additional shockwave erupts around the impact. Every living entity within
 * shockwave_radius takes damage that scales with the fall distance, gets extra
 * knockback away from the impact point, and is slowed - plus an End-flavored
 * particle ring and an explosion sound.
 *
 * HOW IT WORKS: postHit runs after a melee hit lands. We snapshot the smash
 * condition and fall distance BEFORE calling super.postHit, because the
 * vanilla mace resets the fall distance in there. The shockwave itself then
 * runs server-side only.
 */
public class EndUpgradedMaceItem extends MaceItem {

	public EndUpgradedMaceItem(Settings settings) {
		super(settings);
	}

	/**
	 * Attack damage/speed attribute modifiers, mirroring how the vanilla mace
	 * builds its own (the mace has no ToolMaterial). Values come from config.
	 */
	public static AttributeModifiersComponent createEndAttributeModifiers() {
		ModConfig.EndUpgradedMace cfg = ModConfig.get().endUpgradedMace;
		return AttributeModifiersComponent.builder()
				.add(EntityAttributes.GENERIC_ATTACK_DAMAGE,
						new EntityAttributeModifier(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID,
								cfg.bonusDamage, EntityAttributeModifier.Operation.ADD_VALUE),
						AttributeModifierSlot.MAINHAND)
				.add(EntityAttributes.GENERIC_ATTACK_SPEED,
						new EntityAttributeModifier(Item.BASE_ATTACK_SPEED_MODIFIER_ID,
								cfg.attackSpeed, EntityAttributeModifier.Operation.ADD_VALUE),
						AttributeModifierSlot.MAINHAND)
				.build();
	}

	/** Same smash condition as the vanilla mace: falling > 1.5 blocks, not gliding on elytra. */
	private static boolean isSmashAttack(LivingEntity attacker) {
		return attacker.fallDistance > 1.5F && !attacker.isFallFlying();
	}

	@Override
	public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		// Snapshot before super.postHit: the vanilla mace resets fallDistance there.
		boolean smash = isSmashAttack(attacker);
		float fallDistance = attacker.fallDistance;

		boolean result = super.postHit(stack, target, attacker);

		if (smash && attacker instanceof PlayerEntity player
				&& attacker.getWorld() instanceof ServerWorld world) {
			releaseShockwave(world, player, target, fallDistance);
		}
		return result;
	}

	private static void releaseShockwave(ServerWorld world, PlayerEntity player,
			LivingEntity impactTarget, float fallDistance) {
		ModConfig.EndUpgradedMace cfg = ModConfig.get().endUpgradedMace;
		if (cfg.shockwaveRadius <= 0.0) {
			return;
		}

		float damage = Math.min(cfg.shockwaveMaxDamage,
				cfg.shockwaveBaseDamage + cfg.shockwaveDamagePerFallBlock * fallDistance);

		double ix = impactTarget.getX();
		double iy = impactTarget.getY();
		double iz = impactTarget.getZ();

		List<LivingEntity> victims = world.getEntitiesByClass(
				LivingEntity.class,
				impactTarget.getBoundingBox().expand(cfg.shockwaveRadius),
				e -> e != impactTarget && e != player
						&& e.isAlive()
						&& e.isAttackable()
						&& !player.isTeammate(e));

		for (LivingEntity victim : victims) {
			if (damage > 0.0F) {
				victim.damage(player.getDamageSources().playerAttack(player), damage);
			}
			if (cfg.shockwaveKnockback > 0.0F) {
				// takeKnockback pushes the entity away from the given direction vector,
				// so (impact - victim) sends everything radially outward from the impact.
				victim.takeKnockback(cfg.shockwaveKnockback, ix - victim.getX(), iz - victim.getZ());
			}
			if (cfg.slownessDurationTicks > 0) {
				victim.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,
						cfg.slownessDurationTicks, cfg.slownessAmplifier), player);
			}
		}

		// Expanding End-flavored particle ring at ground level around the impact.
		int points = 24;
		for (int ring = 1; ring <= 2; ring++) {
			double r = cfg.shockwaveRadius * ring / 2.0;
			for (int i = 0; i < points; i++) {
				double angle = 2.0 * Math.PI * i / points;
				world.spawnParticles(ParticleTypes.REVERSE_PORTAL,
						ix + Math.cos(angle) * r, iy + 0.2, iz + Math.sin(angle) * r,
						1, 0.05, 0.1, 0.05, 0.02);
			}
		}
		world.spawnParticles(ParticleTypes.EXPLOSION, ix, iy + 0.5, iz, 1, 0.0, 0.0, 0.0, 0.0);
		// .value(): ENTITY_GENERIC_EXPLODE is a RegistryEntry<SoundEvent> since 1.20.5.
		world.playSound(null, ix, iy, iz,
				SoundEvents.ENTITY_GENERIC_EXPLODE.value(), SoundCategory.PLAYERS, 0.7F, 1.4F);
	}

	@Override
	public int getEnchantability() {
		// Item's default is 0; give the mace a proper enchanting-table value.
		return ModConfig.get().endUpgradedMace.enchantability;
	}

	@Override
	public boolean canRepair(ItemStack stack, ItemStack ingredient) {
		// Vanilla mace repairs with breeze rods; ours additionally accepts Endurium ingots.
		// (Called at repair time, long after ModItems has finished registering.)
		return ingredient.isOf(ModItems.ENDURIUM_INGOT) || super.canRepair(stack, ingredient);
	}

	@Override
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
		tooltip.add(Text.translatable("item.ultimate_end_tier.end_upgraded_mace.tooltip")
				.formatted(Formatting.LIGHT_PURPLE));
		super.appendTooltip(stack, context, tooltip, type);
	}
}
