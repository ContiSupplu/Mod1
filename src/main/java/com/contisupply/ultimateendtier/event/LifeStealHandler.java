package com.contisupply.ultimateendtier.event;

import com.contisupply.ultimateendtier.config.ModConfig;
import com.contisupply.ultimateendtier.item.EnduriumScytheItem;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.LivingEntity;

/**
 * Life steal for the Endurium Reaper Scythe.
 *
 * Uses Fabric API's ServerLivingEntityEvents.AFTER_DAMAGE, which fires
 * server-side after damage has actually been applied. That gives us the REAL
 * damage taken (post armor, resistance, absorption), so the heal is a true
 * percentage of damage dealt rather than the weapon's paper stats.
 *
 * Both the direct scythe hit and the scythe's AoE sweep hits are player-
 * attributed damage sources, so every victim of a swing feeds the heal.
 */
public final class LifeStealHandler {

	private LifeStealHandler() {
	}

	public static void register() {
		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
			if (blocked || damageTaken <= 0.0F) {
				return;
			}
			if (!(source.getAttacker() instanceof LivingEntity attacker) || !attacker.isAlive()) {
				return;
			}
			// Only when the hit came from the scythe in the attacker's main hand.
			if (!(attacker.getMainHandStack().getItem() instanceof EnduriumScytheItem)) {
				return;
			}
			float percent = ModConfig.get().enduriumScythe.lifeStealPercent;
			if (percent > 0.0F) {
				attacker.heal(damageTaken * percent);
			}
		});
	}
}
