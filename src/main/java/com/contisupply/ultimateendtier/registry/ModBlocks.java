package com.contisupply.ultimateendtier.registry;

import com.contisupply.ultimateendtier.UltimateEndTier;
import com.contisupply.ultimateendtier.config.ModConfig;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.intprovider.UniformIntProvider;

/**
 * Block registration.
 *
 * Endurium Ore generates only in The End (see ModWorldGen + the JSON files in
 * data/ultimate_end_tier/worldgen/). It drops Raw Endurium (Fortune applies)
 * or itself with Silk Touch - see data/ultimate_end_tier/loot_table/blocks/.
 * Hardness/blast resistance/XP are configurable.
 */
public final class ModBlocks {

	public static final Block ENDURIUM_ORE = new ExperienceDroppingBlock(
			UniformIntProvider.create(ModConfig.get().oreBlock.minXp, ModConfig.get().oreBlock.maxXp),
			AbstractBlock.Settings.create()
					.mapColor(MapColor.BLACK)
					.requiresTool() // no drops without the right pickaxe
					.strength(ModConfig.get().oreBlock.hardness, ModConfig.get().oreBlock.blastResistance)
					.sounds(BlockSoundGroup.DEEPSLATE));

	public static Item ENDURIUM_ORE_ITEM;

	private ModBlocks() {
	}

	public static void register() {
		Registry.register(Registries.BLOCK, UltimateEndTier.id("endurium_ore"), ENDURIUM_ORE);

		BlockItem blockItem = new BlockItem(ENDURIUM_ORE, new Item.Settings().fireproof());
		ENDURIUM_ORE_ITEM = Registry.register(Registries.ITEM, UltimateEndTier.id("endurium_ore"), blockItem);
		// Populate the Block -> Item map so Block#asItem() (pick-block etc.) works,
		// the same call vanilla's Items.register does for its own BlockItems.
		blockItem.appendBlocks(Item.BLOCK_ITEMS, blockItem);
	}
}
