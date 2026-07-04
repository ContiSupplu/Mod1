package com.contisupply.ultimateendtier.material;

import com.contisupply.ultimateendtier.config.ModConfig;
import com.contisupply.ultimateendtier.registry.ModItems;
import net.minecraft.block.Block;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

/**
 * The Endurium tool tier - one step above Netherite.
 *
 * Defaults (Netherite in parentheses):
 *   durability 3072 (2031), mining speed 11.0 (9.0),
 *   material attack bonus 5.0 (4.0), enchantability 20 (15).
 * All of these are read from the config so they can be tuned.
 *
 * Harvest level: since 1.20.5 the "mining level" is expressed as an inverse
 * block tag. We reuse INCORRECT_FOR_NETHERITE_TOOL, meaning Endurium tools can
 * mine everything Netherite tools can (there is no block above that in vanilla).
 */
public final class EnduriumToolMaterial implements ToolMaterial {
	public static final EnduriumToolMaterial INSTANCE = new EnduriumToolMaterial();

	private EnduriumToolMaterial() {
	}

	private static ModConfig.EnduriumTier cfg() {
		return ModConfig.get().enduriumTier;
	}

	@Override
	public int getDurability() {
		return cfg().toolDurability;
	}

	@Override
	public float getMiningSpeedMultiplier() {
		return cfg().miningSpeed;
	}

	@Override
	public float getAttackDamage() {
		return cfg().materialAttackBonus;
	}

	@Override
	public TagKey<Block> getInverseTag() {
		return BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
	}

	@Override
	public int getEnchantability() {
		return cfg().enchantability;
	}

	@Override
	public Ingredient getRepairIngredient() {
		// Evaluated lazily (on anvil repair), long after item registration.
		return Ingredient.ofItems(ModItems.ENDURIUM_INGOT);
	}
}
