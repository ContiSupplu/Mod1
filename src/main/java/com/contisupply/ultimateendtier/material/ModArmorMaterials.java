package com.contisupply.ultimateendtier.material;

import com.contisupply.ultimateendtier.UltimateEndTier;
import com.contisupply.ultimateendtier.config.ModConfig;
import com.contisupply.ultimateendtier.registry.ModItems;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Endurium armor material - one step above Netherite.
 *
 * Since 1.20.5 armor materials are a registered record; protection, toughness
 * and knockback resistance live here, while per-piece durability is set on the
 * item via Item.Settings.maxDamage (see ModItems).
 *
 * Defaults (Netherite in parentheses): 4/9/7/4 protection (3/8/6/3),
 * toughness 4.0 (3.0), knockback resistance 0.15 (0.1). All configurable.
 *
 * Worn armor texture layers resolve to:
 *   assets/ultimate_end_tier/textures/models/armor/endurium_layer_1.png
 *   assets/ultimate_end_tier/textures/models/armor/endurium_layer_2.png
 */
public final class ModArmorMaterials {
	public static final RegistryEntry<ArmorMaterial> ENDURIUM = registerEndurium();

	private ModArmorMaterials() {
	}

	private static RegistryEntry<ArmorMaterial> registerEndurium() {
		ModConfig.EnduriumArmor cfg = ModConfig.get().enduriumArmor;

		Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
		defense.put(ArmorItem.Type.BOOTS, cfg.bootsProtection);
		defense.put(ArmorItem.Type.LEGGINGS, cfg.leggingsProtection);
		defense.put(ArmorItem.Type.CHESTPLATE, cfg.chestplateProtection);
		defense.put(ArmorItem.Type.HELMET, cfg.helmetProtection);

		return Registry.registerReference(
				Registries.ARMOR_MATERIAL,
				UltimateEndTier.id("endurium"),
				new ArmorMaterial(
						defense,
						cfg.enchantability,
						SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
						// Lazy supplier: the ingot exists by the time repairs happen.
						() -> Ingredient.ofItems(ModItems.ENDURIUM_INGOT),
						List.of(new ArmorMaterial.Layer(UltimateEndTier.id("endurium"))),
						cfg.toughness,
						cfg.knockbackResistance
				)
		);
	}
}
