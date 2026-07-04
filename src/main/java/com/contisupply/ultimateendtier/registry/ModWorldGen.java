package com.contisupply.ultimateendtier.registry;

import com.contisupply.ultimateendtier.UltimateEndTier;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

/**
 * World generation hookup.
 *
 * The ore feature itself is data-driven:
 *   data/ultimate_end_tier/worldgen/configured_feature/endurium_ore.json
 *     (what to place: endurium_ore replacing end_stone, vein size)
 *   data/ultimate_end_tier/worldgen/placed_feature/endurium_ore.json
 *     (where/how often: veins per chunk, height range)
 *
 * This class only injects that placed feature into every End biome via
 * Fabric's Biome Modification API - so the ore generates ONLY in The End.
 */
public final class ModWorldGen {

	public static final RegistryKey<PlacedFeature> ENDURIUM_ORE_PLACED =
			RegistryKey.of(RegistryKeys.PLACED_FEATURE, UltimateEndTier.id("endurium_ore"));

	private ModWorldGen() {
	}

	public static void register() {
		BiomeModifications.addFeature(
				BiomeSelectors.foundInTheEnd(),
				GenerationStep.Feature.UNDERGROUND_ORES,
				ENDURIUM_ORE_PLACED);
	}
}
