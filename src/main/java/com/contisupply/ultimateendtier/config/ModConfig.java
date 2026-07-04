package com.contisupply.ultimateendtier.config;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.contisupply.ultimateendtier.UltimateEndTier;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Simple JSON config, written to config/ultimate_end_tier.json.
 *
 * No external config library is used - GSON ships with Minecraft.
 * Field names are serialized as lower_case_with_underscores.
 *
 * NOTE: most values here are baked into items at registration time,
 * so changing the file requires a GAME RESTART to take effect.
 * Ore generation (vein size / count / height) is data-driven and lives in
 * data/ultimate_end_tier/worldgen/ instead - see the README.
 */
public class ModConfig {

	// ---------------- Endurium tool tier (compare: Netherite = 2031 durability,
	// 9.0 speed, 4.0 attack bonus, 15 enchantability) ----------------
	public EnduriumTier enduriumTier = new EnduriumTier();

	public static class EnduriumTier {
		/** Durability of all Endurium tools/weapons (Netherite: 2031). */
		public int toolDurability = 3072;
		/** Mining speed multiplier (Netherite: 9.0). */
		public float miningSpeed = 11.0F;
		/** Attack damage bonus contributed by the material itself (Netherite: 4.0). */
		public float materialAttackBonus = 5.0F;
		/** Enchantability (Netherite: 15, Gold: 22). */
		public int enchantability = 20;
		/** Extra damage of the Endurium Sword on top of the material bonus.
		 *  Tooltip damage = 1 (player) + material_attack_bonus + this. Default: 1+5+4 = 10 (Netherite sword: 8). */
		public int swordBonusDamage = 4;
		/** Attack speed modifier of the Endurium Sword (-2.4 => 1.6 swings/sec, same as vanilla swords). */
		public float swordAttackSpeed = -2.4F;
	}

	// ---------------- Endurium armor (compare: Netherite = 3/6/8/3 protection,
	// toughness 3.0, knockback resistance 0.1, durability multiplier 37) ----------------
	public EnduriumArmor enduriumArmor = new EnduriumArmor();

	public static class EnduriumArmor {
		public int helmetProtection = 4;        // Netherite: 3
		public int chestplateProtection = 9;    // Netherite: 8
		public int leggingsProtection = 7;      // Netherite: 6
		public int bootsProtection = 4;         // Netherite: 3
		/** Armor toughness per piece (Netherite: 3.0). */
		public float toughness = 4.0F;
		/** Knockback resistance per piece (Netherite: 0.1). */
		public float knockbackResistance = 0.15F;
		/** Durability multiplier per slot (Netherite: 37). */
		public int durabilityMultiplier = 42;
		/** Enchantability (Netherite: 15). */
		public int enchantability = 20;
	}

	// ---------------- Endurium ore block ----------------
	public OreBlock oreBlock = new OreBlock();

	public static class OreBlock {
		/** Mining hardness (Ancient Debris: 30). */
		public float hardness = 30.0F;
		/** Blast resistance (Ancient Debris: 1200). */
		public float blastResistance = 1200.0F;
		/** XP dropped when mined without Silk Touch: random between min and max. */
		public int minXp = 3;
		public int maxXp = 7;
	}

	// ---------------- Ruby Netherite Sword ----------------
	public RubyNetheriteSword rubyNetheriteSword = new RubyNetheriteSword();

	public static class RubyNetheriteSword {
		/** Damage on top of the Netherite material bonus (4.0).
		 *  Tooltip damage = 1 + 4 + this. Default: 11 (Netherite sword: 8). */
		public int bonusDamage = 6;
		/** Attack speed modifier (-2.4 => 1.6 swings/sec). */
		public float attackSpeed = -2.4F;
		/** Max Ender Blink teleport distance in blocks (right-click ability). */
		public double blinkDistance = 12.0;
		/** Cooldown after a blink, in ticks (20 ticks = 1 second). */
		public int blinkCooldownTicks = 100;
		/** Durability consumed per blink. */
		public int blinkDurabilityCost = 2;
	}

	// ---------------- Endurium Reaper Scythe ----------------
	public EnduriumScythe enduriumScythe = new EnduriumScythe();

	public static class EnduriumScythe {
		/** Damage on top of the Endurium material bonus.
		 *  Tooltip damage = 1 + material_attack_bonus + this. Default: 10. */
		public int bonusDamage = 4;
		/** Attack speed modifier (-3.2 => 0.8 swings/sec - slow, heavy weapon). */
		public float attackSpeed = -3.2F;
		/** Fraction of damage dealt that is returned to the player as health.
		 *  0.25 = heal 25% of every hit (including AoE sweep hits). */
		public float lifeStealPercent = 0.25F;
		/** Radius (blocks) around the struck mob that the AoE sweep reaches. */
		public double sweepRadius = 2.0;
		/** AoE sweep victims take this fraction of the player's full attack damage. */
		public float sweepDamageFraction = 0.5F;
	}

	// ---------------- End-Forged Mace ----------------
	public EndUpgradedMace endUpgradedMace = new EndUpgradedMace();

	public static class EndUpgradedMace {
		/** Flat attack damage. Tooltip damage = 1 + this. Default: 9 (vanilla mace: 6).
		 *  Fall-distance smash bonus damage is inherited from the vanilla mace and stacks on top. */
		public int bonusDamage = 8;
		/** Attack speed modifier (-3.4 => 0.6 swings/sec, same as vanilla mace). */
		public float attackSpeed = -3.4F;
		/** Durability (vanilla mace: 500). */
		public int durability = 750;
		/** Enchantability at the enchanting table. */
		public int enchantability = 20;
		/** Radius (blocks) of the End shockwave triggered by a smash attack. */
		public double shockwaveRadius = 3.5;
		/** Shockwave damage = base + per_fall_block * fall distance, capped at max. */
		public float shockwaveBaseDamage = 4.0F;
		public float shockwaveDamagePerFallBlock = 0.5F;
		public float shockwaveMaxDamage = 12.0F;
		/** Extra knockback applied to shockwave victims (on top of the vanilla mace knockback). */
		public float shockwaveKnockback = 0.8F;
		/** Slowness applied to shockwave victims: duration in ticks and amplifier (1 = Slowness II). */
		public int slownessDurationTicks = 60;
		public int slownessAmplifier = 1;
	}

	// ---------------- loading / saving ----------------

	private static final Gson GSON = new GsonBuilder()
			.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
			.setPrettyPrinting()
			.create();

	private static ModConfig INSTANCE = new ModConfig();

	public static ModConfig get() {
		return INSTANCE;
	}

	/**
	 * Reads config/ultimate_end_tier.json if present (missing fields keep their
	 * defaults), then rewrites the file so newly added options always show up.
	 */
	public static void load() {
		Path path = FabricLoader.getInstance().getConfigDir().resolve(UltimateEndTier.MOD_ID + ".json");
		if (Files.exists(path)) {
			try (Reader reader = Files.newBufferedReader(path)) {
				ModConfig loaded = GSON.fromJson(reader, ModConfig.class);
				if (loaded != null) {
					loaded.fillMissingSections();
					INSTANCE = loaded;
				}
			} catch (Exception e) {
				UltimateEndTier.LOGGER.error("Failed to read {} - using default values", path, e);
			}
		}
		try (Writer writer = Files.newBufferedWriter(path)) {
			GSON.toJson(INSTANCE, writer);
		} catch (Exception e) {
			UltimateEndTier.LOGGER.error("Failed to write {}", path, e);
		}
	}

	/** Guards against a hand-edited file that sets a whole section to null. */
	private void fillMissingSections() {
		if (enduriumTier == null) enduriumTier = new EnduriumTier();
		if (enduriumArmor == null) enduriumArmor = new EnduriumArmor();
		if (oreBlock == null) oreBlock = new OreBlock();
		if (rubyNetheriteSword == null) rubyNetheriteSword = new RubyNetheriteSword();
		if (enduriumScythe == null) enduriumScythe = new EnduriumScythe();
		if (endUpgradedMace == null) endUpgradedMace = new EndUpgradedMace();
	}
}
