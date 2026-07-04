package com.contisupply.ultimateendtier.registry;

import com.contisupply.ultimateendtier.UltimateEndTier;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;

/**
 * A dedicated "Ultimate End Tier" creative inventory tab containing everything
 * the mod adds. Must be registered AFTER ModBlocks/ModItems.
 */
public final class ModItemGroups {

	private ModItemGroups() {
	}

	public static void register() {
		ItemGroup group = FabricItemGroup.builder()
				.icon(() -> new ItemStack(ModItems.ENDURIUM_INGOT))
				.displayName(Text.translatable("itemGroup.ultimate_end_tier.main"))
				.entries((displayContext, entries) -> {
					entries.add(ModBlocks.ENDURIUM_ORE_ITEM);
					entries.add(ModItems.RAW_ENDURIUM);
					entries.add(ModItems.ENDURIUM_INGOT);
					entries.add(ModItems.END_RUBY);
					entries.add(ModItems.ENDURIUM_SWORD);
					entries.add(ModItems.ENDURIUM_PICKAXE);
					entries.add(ModItems.ENDURIUM_AXE);
					entries.add(ModItems.ENDURIUM_SHOVEL);
					entries.add(ModItems.ENDURIUM_HOE);
					entries.add(ModItems.ENDURIUM_HELMET);
					entries.add(ModItems.ENDURIUM_CHESTPLATE);
					entries.add(ModItems.ENDURIUM_LEGGINGS);
					entries.add(ModItems.ENDURIUM_BOOTS);
					entries.add(ModItems.RUBY_NETHERITE_SWORD);
					entries.add(ModItems.ENDURIUM_SCYTHE);
					entries.add(ModItems.END_UPGRADED_MACE);
				})
				.build();

		Registry.register(Registries.ITEM_GROUP, UltimateEndTier.id("main"), group);
	}
}
