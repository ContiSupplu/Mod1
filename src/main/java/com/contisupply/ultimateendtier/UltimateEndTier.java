package com.contisupply.ultimateendtier;

import com.contisupply.ultimateendtier.config.ModConfig;
import com.contisupply.ultimateendtier.event.LifeStealHandler;
import com.contisupply.ultimateendtier.registry.ModBlocks;
import com.contisupply.ultimateendtier.registry.ModItemGroups;
import com.contisupply.ultimateendtier.registry.ModItems;
import com.contisupply.ultimateendtier.registry.ModWorldGen;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ultimate End Tier - main entrypoint.
 *
 * Adds Endurium, an end-game material found only in The End, with a full
 * tool/armor tier above Netherite plus three ability weapons:
 * - Ruby Netherite Sword (Ender Blink teleport on right-click)
 * - Endurium Reaper Scythe (AoE sweep + life steal)
 * - End-Forged Mace (vanilla mace smash mechanic + End shockwave)
 *
 * IMPORTANT: the config is loaded FIRST, because item/armor stats are baked
 * into the registered items. Config changes therefore require a game restart.
 */
public class UltimateEndTier implements ModInitializer {
	public static final String MOD_ID = "ultimate_end_tier";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	/** Helper to build an Identifier in this mod's namespace. */
	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		// Order matters: config -> blocks -> items -> creative tab -> worldgen -> events.
		ModConfig.load();
		ModBlocks.register();
		ModItems.register();
		ModItemGroups.register();
		ModWorldGen.register();
		LifeStealHandler.register();

		LOGGER.info("Ultimate End Tier initialized. Endurium awaits in The End.");
	}
}
