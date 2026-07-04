package com.contisupply.ultimateendtier.item;

import com.contisupply.ultimateendtier.config.ModConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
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

import java.util.List;

/**
 * Endurium Reaper Scythe.
 *
 * ABILITIES:
 * 1. AoE reap - implemented here in postHit (called after a melee hit lands):
 *    every other living entity within sweep_radius blocks of the struck mob
 *    takes sweep_damage_fraction of the player's full attack damage, with a
 *    small knockback, sweep particles and the sweep sound. Unlike the vanilla
 *    sweeping edge this always triggers, even on jump/sprint crits.
 * 2. Life steal - implemented in {@link com.contisupply.ultimateendtier.event.LifeStealHandler}
 *    via Fabric's ServerLivingEntityEvents.AFTER_DAMAGE event, so the heal is
 *    based on the damage the victim ACTUALLY took (after armor/resistance),
 *    not the theoretical weapon damage. AoE victims feed the life steal too.
 *
 * Teammates, the player, and the primary target (already damaged by the swing
 * itself) are excluded from the sweep.
 */
public class EnduriumScytheItem extends SwordItem {

	public EnduriumScytheItem(ToolMaterial material, Settings settings) {
		super(material, settings);
	}

	@Override
	public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		if (attacker instanceof PlayerEntity player && attacker.getWorld() instanceof ServerWorld world) {
			ModConfig.EnduriumScythe cfg = ModConfig.get().enduriumScythe;

			float fullDamage = (float) player.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
			float sweepDamage = fullDamage * cfg.sweepDamageFraction;

			if (sweepDamage > 0.0F && cfg.sweepRadius > 0.0) {
				List<LivingEntity> victims = world.getEntitiesByClass(
						LivingEntity.class,
						target.getBoundingBox().expand(cfg.sweepRadius),
						e -> e != target && e != player
								&& e.isAlive()
								&& e.isAttackable()
								&& !player.isTeammate(e));

				for (LivingEntity victim : victims) {
					// Same knockback direction math as the vanilla sweep attack.
					victim.takeKnockback(0.4,
							Math.sin(Math.toRadians(player.getYaw())),
							-Math.cos(Math.toRadians(player.getYaw())));
					// Player-attributed damage: mobs aggro correctly, kills count
					// for the player, and LifeStealHandler picks these hits up too.
					victim.damage(player.getDamageSources().playerAttack(player), sweepDamage);
				}

				world.spawnParticles(ParticleTypes.SWEEP_ATTACK,
						target.getX(), target.getBodyY(0.5), target.getZ(),
						2, 0.6, 0.2, 0.6, 0.0);
				world.playSound(null, player.getX(), player.getY(), player.getZ(),
						SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, SoundCategory.PLAYERS, 1.0F, 1.0F);
			}
		}
		return super.postHit(stack, target, attacker);
	}

	@Override
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
		tooltip.add(Text.translatable("item.ultimate_end_tier.endurium_scythe.tooltip")
				.formatted(Formatting.LIGHT_PURPLE));
		super.appendTooltip(stack, context, tooltip, type);
	}
}
