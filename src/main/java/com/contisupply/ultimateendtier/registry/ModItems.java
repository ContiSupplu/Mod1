package com.contisupply.ultimateendtier.registry;

import com.contisupply.ultimateendtier.UltimateEndTier;
import com.contisupply.ultimateendtier.config.ModConfig;
import com.contisupply.ultimateendtier.item.EndUpgradedMaceItem;
import com.contisupply.ultimateendtier.item.EnduriumScytheItem;
import com.contisupply.ultimateendtier.item.RubyNetheriteSwordItem;
import com.contisupply.ultimateendtier.material.EnduriumToolMaterial;
import com.contisupply.ultimateendtier.material.ModArmorMaterials;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Rarity;

/**
 * Item registration.
 *
 * Since 1.20.5, attack damage/speed are attribute-modifier components supplied
 * via Item.Settings, and tool durability comes from the ToolMaterial. Because
 * the config is loaded before this class is touched (see UltimateEndTier),
 * every stat below is config-driven at registration time.
 *
 * Resulting tooltip attack damage (defaults):
 *   Endurium Sword 10 | Ruby Netherite Sword 11 | Reaper Scythe 10 |
 *   End-Forged Mace 9 (+ fall-scaling smash bonus) | Netherite Sword 8.
 */
public final class ModItems {

	// ---- materials ----
	public static final Item RAW_ENDURIUM = new Item(
			new Item.Settings().fireproof().rarity(Rarity.UNCOMMON));
	public static final Item ENDURIUM_INGOT = new Item(
			new Item.Settings().fireproof().rarity(Rarity.RARE));
	public static final Item END_RUBY = new Item(
			new Item.Settings().fireproof().rarity(Rarity.RARE));

	// ---- Endurium tools (durability comes from EnduriumToolMaterial) ----
	public static final Item ENDURIUM_SWORD = new SwordItem(
			EnduriumToolMaterial.INSTANCE,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.attributeModifiers(SwordItem.createAttributeModifiers(
							EnduriumToolMaterial.INSTANCE,
							ModConfig.get().enduriumTier.swordBonusDamage,
							ModConfig.get().enduriumTier.swordAttackSpeed)));

	// Tool damage/speed offsets mirror the vanilla Netherite tools.
	public static final Item ENDURIUM_PICKAXE = new PickaxeItem(
			EnduriumToolMaterial.INSTANCE,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.attributeModifiers(MiningToolItem.createAttributeModifiers(
							EnduriumToolMaterial.INSTANCE, 1.0F, -2.8F)));

	public static final Item ENDURIUM_AXE = new AxeItem(
			EnduriumToolMaterial.INSTANCE,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.attributeModifiers(MiningToolItem.createAttributeModifiers(
							EnduriumToolMaterial.INSTANCE, 5.0F, -3.0F)));

	public static final Item ENDURIUM_SHOVEL = new ShovelItem(
			EnduriumToolMaterial.INSTANCE,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.attributeModifiers(MiningToolItem.createAttributeModifiers(
							EnduriumToolMaterial.INSTANCE, 1.5F, -3.0F)));

	public static final Item ENDURIUM_HOE = new HoeItem(
			EnduriumToolMaterial.INSTANCE,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.attributeModifiers(MiningToolItem.createAttributeModifiers(
							EnduriumToolMaterial.INSTANCE,
							-ModConfig.get().enduriumTier.materialAttackBonus, 0.0F)));

	// ---- Endurium armor (protection/toughness live in the ArmorMaterial;
	// per-piece durability = slot base * configurable multiplier) ----
	public static final Item ENDURIUM_HELMET = new ArmorItem(
			ModArmorMaterials.ENDURIUM, ArmorItem.Type.HELMET,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.maxDamage(ArmorItem.Type.HELMET.getMaxDamage(
							ModConfig.get().enduriumArmor.durabilityMultiplier)));
	public static final Item ENDURIUM_CHESTPLATE = new ArmorItem(
			ModArmorMaterials.ENDURIUM, ArmorItem.Type.CHESTPLATE,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(
							ModConfig.get().enduriumArmor.durabilityMultiplier)));
	public static final Item ENDURIUM_LEGGINGS = new ArmorItem(
			ModArmorMaterials.ENDURIUM, ArmorItem.Type.LEGGINGS,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(
							ModConfig.get().enduriumArmor.durabilityMultiplier)));
	public static final Item ENDURIUM_BOOTS = new ArmorItem(
			ModArmorMaterials.ENDURIUM, ArmorItem.Type.BOOTS,
			new Item.Settings().fireproof().rarity(Rarity.RARE)
					.maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(
							ModConfig.get().enduriumArmor.durabilityMultiplier)));

	// ---- ability weapons ----
	// Ruby Netherite Sword stays on the Netherite tier (it IS a netherite sword,
	// upgraded with End Rubies), so it anvil-repairs with netherite ingots.
	public static final Item RUBY_NETHERITE_SWORD = new RubyNetheriteSwordItem(
			ToolMaterials.NETHERITE,
			new Item.Settings().fireproof().rarity(Rarity.EPIC)
					.attributeModifiers(SwordItem.createAttributeModifiers(
							ToolMaterials.NETHERITE,
							ModConfig.get().rubyNetheriteSword.bonusDamage,
							ModConfig.get().rubyNetheriteSword.attackSpeed)));

	public static final Item ENDURIUM_SCYTHE = new EnduriumScytheItem(
			EnduriumToolMaterial.INSTANCE,
			new Item.Settings().fireproof().rarity(Rarity.EPIC)
					.attributeModifiers(SwordItem.createAttributeModifiers(
							EnduriumToolMaterial.INSTANCE,
							ModConfig.get().enduriumScythe.bonusDamage,
							ModConfig.get().enduriumScythe.attackSpeed)));

	// The mace is not a ToolItem, so durability is set directly on the settings.
	public static final Item END_UPGRADED_MACE = new EndUpgradedMaceItem(
			new Item.Settings().fireproof().rarity(Rarity.EPIC)
					.maxDamage(ModConfig.get().endUpgradedMace.durability)
					.attributeModifiers(EndUpgradedMaceItem.createEndAttributeModifiers()));

	private ModItems() {
	}

	private static void register(String name, Item item) {
		Registry.register(Registries.ITEM, UltimateEndTier.id(name), item);
	}

	public static void register() {
		register("raw_endurium", RAW_ENDURIUM);
		register("endurium_ingot", ENDURIUM_INGOT);
		register("end_ruby", END_RUBY);

		register("endurium_sword", ENDURIUM_SWORD);
		register("endurium_pickaxe", ENDURIUM_PICKAXE);
		register("endurium_axe", ENDURIUM_AXE);
		register("endurium_shovel", ENDURIUM_SHOVEL);
		register("endurium_hoe", ENDURIUM_HOE);

		register("endurium_helmet", ENDURIUM_HELMET);
		register("endurium_chestplate", ENDURIUM_CHESTPLATE);
		register("endurium_leggings", ENDURIUM_LEGGINGS);
		register("endurium_boots", ENDURIUM_BOOTS);

		register("ruby_netherite_sword", RUBY_NETHERITE_SWORD);
		register("endurium_scythe", ENDURIUM_SCYTHE);
		register("end_upgraded_mace", END_UPGRADED_MACE);
	}
}
