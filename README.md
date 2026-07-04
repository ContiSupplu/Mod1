# Ultimate End Tier

A Fabric mod for **Minecraft 1.21.1** (Yarn mappings `1.21.1+build.3`, Java 21) that adds
**Endurium** — an end-game ore found only in The End — with a full tool/armor tier **above
Netherite** and three unique ability weapons.

| | |
|---|---|
| Mod loader | **Fabric** (requires [Fabric Loader](https://fabricmc.net/use/) ≥ 0.16 and [Fabric API](https://modrinth.com/mod/fabric-api)) |
| Minecraft | 1.21.1 |
| Java | 21 |
| Mod ID | `ultimate_end_tier` |

---

## Contents

1. [What the mod adds](#what-the-mod-adds)
2. [Build / install instructions](#build--install-instructions)
3. [Config reference (every value)](#config-reference)
4. [Texture & model drop-in guide](#texture--model-drop-in-guide)
5. [How the abilities are implemented](#how-the-abilities-are-implemented)
6. [Limitations & things left for you](#limitations--things-left-for-you)
7. [Verification status](#verification-status)

---

## What the mod adds

### Endurium ore & material chain
- **Endurium Ore** generates **only in The End**, embedded in end stone
  (default: 4 veins per chunk, vein size 4, y = 16–60). Needs a **diamond-or-better pickaxe**;
  drops **Raw Endurium** (Fortune applies) or itself with Silk Touch, plus 3–7 XP.
- **Raw Endurium** and the ore both **smelt/blast into Endurium Ingots**.
- **End Ruby** — gem crafted from 4 Endurium Ingots around an Eye of Ender; used for the Ruby Netherite Sword.

### Endurium tier (defaults, Netherite in parentheses — all configurable)
| Stat | Endurium | (Netherite) |
|---|---|---|
| Tool durability | **3072** | 2031 |
| Mining speed | **11.0** | 9.0 |
| Material attack bonus | **5.0** | 4.0 |
| Enchantability | **20** | 15 |
| Harvest level | Netherite-equivalent (mines everything Netherite can) | — |
| Sword tooltip damage | **10** | 8 |
| Armor protection (H/C/L/B) | **4 / 9 / 7 / 4** (27 total... caps at 20 shown in-game) | 3 / 8 / 6 / 3 |
| Armor toughness | **4.0** per piece | 3.0 |
| Knockback resistance | **0.15** per piece | 0.1 |
| Armor durability multiplier | **42** | 37 |

Full tool set (sword/pickaxe/axe/shovel/hoe) + full armor set, all fireproof like Netherite.
Everything appears in its own **Ultimate End Tier** creative tab.

### The three ability weapons
| Weapon | Tooltip damage | Ability |
|---|---|---|
| **Ruby Netherite Sword** | **11** (vanilla Netherite sword: 8) | **Ender Blink** *(my proposal, since the choice was left open)*: right-click teleports you up to 12 blocks toward where you're looking — it stops at walls, never puts you inside a block, clears fall damage, costs 2 durability, 5 s cooldown. |
| **Endurium Reaper Scythe** | **10**, slow heavy swing (0.8 atk/s) | **Reap & Life Steal**: every melee hit also strikes all living entities within 2 blocks of the target for 50 % of your attack damage (true AoE, works on crits), and you **heal 25 % of all damage actually dealt** — including the AoE hits. |
| **End-Forged Mace** | **9** flat (vanilla mace: 6) + inherited fall-scaling smash bonus | **Void Shockwave**: builds on the vanilla mace. On a smash attack (falling > 1.5 blocks), an extra shockwave hits everything within 3.5 blocks for `4 + 0.5 × fall-distance` damage (cap 12), with extra knockback, Slowness II, an End particle ring and an explosion sound. Also keeps vanilla mace behavior: fall-damage negation, Density/Breach/Wind Burst enchantments (repairs with breeze rods *or* Endurium ingots). |

### Recipes
- Tools/armor: standard vanilla shapes with **Endurium Ingots** (+ sticks).
- **End Ruby**: 4 Endurium Ingots around 1 Eye of Ender (diamond shape).
- **Ruby Netherite Sword**: shapeless — Netherite Sword + 2 End Rubies + 1 Endurium Ingot.
- **Reaper Scythe**: 3 ingots across the top, 2 sticks down the right column.
- **End-Forged Mace**: 4 Endurium Ingots around 1 vanilla Mace.
- Smelting/blasting for ore → ingot and raw → ingot.

---

## Build / install instructions

### Building the mod
```bash
# from the repo root (Java 21 required)
./gradlew build        # Windows: gradlew.bat build
```
The first run downloads Gradle 8.12, Minecraft, mappings and Fabric — it needs internet
access. The finished jar lands in `build/libs/ultimate-end-tier-1.0.0.jar`
(ignore the `-sources` jar).

### Testing in the dev environment
```bash
./gradlew runClient    # launches a dev Minecraft client with the mod loaded
./gradlew runServer    # dev server (accept eula in run/eula.txt first)
```

### Installing in a normal game
1. Install [Fabric Loader](https://fabricmc.net/use/) for 1.21.1.
2. Drop **both** of these into your `mods/` folder:
   - `ultimate-end-tier-1.0.0.jar`
   - [Fabric API](https://modrinth.com/mod/fabric-api) for 1.21.1
3. Start the game. The config file appears at `config/ultimate_end_tier.json` after first launch.

### Updating dependency versions
Pinned versions live in `gradle.properties`. `fabric_version` is pinned to
`0.102.0+1.21.1`; any newer `+1.21.1` build from
[Modrinth](https://modrinth.com/mod/fabric-api/versions) also works.

---

## Config reference

File: **`config/ultimate_end_tier.json`** (auto-created on first launch; JSON, snake_case keys).

> ⚠ **Restart required**: stats are baked into items during game start-up, so edits apply
> on the next launch. Ore *generation* is not in this file — see
> [Limitations](#limitations--things-left-for-you).

### `endurium_tier`
| Key | Default | Meaning |
|---|---|---|
| `tool_durability` | 3072 | Durability of all Endurium tools & the scythe (Netherite: 2031) |
| `mining_speed` | 11.0 | Mining speed multiplier (Netherite: 9.0) |
| `material_attack_bonus` | 5.0 | Damage the material itself contributes to every tool (Netherite: 4.0) |
| `enchantability` | 20 | Enchanting-table quality (Netherite: 15) |
| `sword_bonus_damage` | 4 | Endurium Sword damage on top of the material bonus; tooltip = 1 + 5 + 4 = 10 |
| `sword_attack_speed` | −2.4 | Attack speed modifier (−2.4 ⇒ 1.6 swings/s, vanilla sword speed) |

### `endurium_armor`
| Key | Default | Meaning |
|---|---|---|
| `helmet_protection` | 4 | Armor points (Netherite: 3) |
| `chestplate_protection` | 9 | Armor points (Netherite: 8) |
| `leggings_protection` | 7 | Armor points (Netherite: 6) |
| `boots_protection` | 4 | Armor points (Netherite: 3) |
| `toughness` | 4.0 | Armor toughness per piece (Netherite: 3.0) |
| `knockback_resistance` | 0.15 | Knockback resistance per piece (Netherite: 0.1) |
| `durability_multiplier` | 42 | Per-slot durability multiplier (Netherite: 37) |
| `enchantability` | 20 | Enchanting-table quality |

### `ore_block`
| Key | Default | Meaning |
|---|---|---|
| `hardness` | 30.0 | Mining time factor (Ancient Debris: 30) |
| `blast_resistance` | 1200.0 | Explosion resistance (Ancient Debris: 1200) |
| `min_xp` / `max_xp` | 3 / 7 | XP dropped when mined without Silk Touch |

### `ruby_netherite_sword`
| Key | Default | Meaning |
|---|---|---|
| `bonus_damage` | 6 | Damage on top of Netherite's 4.0 material bonus; tooltip = 1 + 4 + 6 = 11 |
| `attack_speed` | −2.4 | Attack speed modifier |
| `blink_distance` | 12.0 | Max Ender Blink range in blocks |
| `blink_cooldown_ticks` | 100 | Cooldown after a blink (20 ticks = 1 s) |
| `blink_durability_cost` | 2 | Durability consumed per blink |

### `endurium_scythe`
| Key | Default | Meaning |
|---|---|---|
| `bonus_damage` | 4 | Damage on top of the Endurium material bonus; tooltip = 1 + 5 + 4 = 10 |
| `attack_speed` | −3.2 | Attack speed modifier (0.8 swings/s — heavy weapon) |
| `life_steal_percent` | 0.25 | Fraction of damage *actually dealt* returned as health (0.25 = 25 %) |
| `sweep_radius` | 2.0 | AoE radius in blocks around the struck mob |
| `sweep_damage_fraction` | 0.5 | AoE victims take this fraction of your full attack damage |

### `end_upgraded_mace`
| Key | Default | Meaning |
|---|---|---|
| `bonus_damage` | 8 | Flat damage; tooltip = 1 + 8 = 9 (vanilla mace: 6). Smash bonus stacks on top |
| `attack_speed` | −3.4 | Attack speed modifier (0.6 swings/s, vanilla mace speed) |
| `durability` | 750 | Max durability (vanilla mace: 500) |
| `enchantability` | 20 | Enchanting-table quality |
| `shockwave_radius` | 3.5 | Void Shockwave radius in blocks |
| `shockwave_base_damage` | 4.0 | Flat shockwave damage |
| `shockwave_damage_per_fall_block` | 0.5 | Extra shockwave damage per block fallen |
| `shockwave_max_damage` | 12.0 | Shockwave damage cap |
| `shockwave_knockback` | 0.8 | Extra knockback for shockwave victims |
| `slowness_duration_ticks` | 60 | Slowness duration (60 = 3 s); 0 disables |
| `slowness_amplifier` | 1 | Slowness level minus 1 (1 = Slowness II) |

---

## Texture & model drop-in guide

Simple **placeholder textures are already included** so the mod renders without missing-texture
checkerboards. Replace them with real art at exactly these paths (all PNG):

| File (under `src/main/resources/assets/ultimate_end_tier/`) | Size | What it is |
|---|---|---|
| `textures/block/endurium_ore.png` | 16×16 | Ore block (all six faces) |
| `textures/item/raw_endurium.png` | 16×16 | Raw drop |
| `textures/item/endurium_ingot.png` | 16×16 | Ingot |
| `textures/item/end_ruby.png` | 16×16 | Gem |
| `textures/item/endurium_sword.png` | 16×16 | Sword |
| `textures/item/endurium_pickaxe.png` | 16×16 | Pickaxe |
| `textures/item/endurium_axe.png` | 16×16 | Axe |
| `textures/item/endurium_shovel.png` | 16×16 | Shovel |
| `textures/item/endurium_hoe.png` | 16×16 | Hoe |
| `textures/item/endurium_helmet.png` | 16×16 | Helmet (inventory icon) |
| `textures/item/endurium_chestplate.png` | 16×16 | Chestplate (inventory icon) |
| `textures/item/endurium_leggings.png` | 16×16 | Leggings (inventory icon) |
| `textures/item/endurium_boots.png` | 16×16 | Boots (inventory icon) |
| `textures/item/ruby_netherite_sword.png` | 16×16 | Ruby Netherite Sword |
| `textures/item/endurium_scythe.png` | 16×16 | Reaper Scythe |
| `textures/item/end_upgraded_mace.png` | 16×16 | End-Forged Mace |
| `textures/models/armor/endurium_layer_1.png` | 64×32 | Worn armor: helmet/chest/boots layer |
| `textures/models/armor/endurium_layer_2.png` | 64×32 | Worn armor: leggings layer |
| `icon.png` | 128×128 | Mod icon (mod menu / mod list) |

The matching **model JSONs already exist** (`models/item/*.json`, `models/block/endurium_ore.json`,
`blockstates/endurium_ore.json`) — you only need to swap the PNGs. If you ever rename an item,
its model JSON must keep the same name as the item's registry id.

---

## How the abilities are implemented

- **Ender Blink** — `RubyNetheriteSwordItem` overrides `Item#use` (right-click). Server-side it
  raycasts along the look vector (so the blink stops at the first wall), then walks back along
  the ray until both the feet and head block positions are collision-free before teleporting.
- **Reap AoE** — `EnduriumScytheItem` overrides `Item#postHit` (runs after a melee hit lands)
  and damages every `LivingEntity` in a box around the target with a *player-attributed* damage
  source, so mobs aggro correctly and kills count as yours.
- **Life Steal** — `LifeStealHandler` registers Fabric API's
  `ServerLivingEntityEvents.AFTER_DAMAGE`, which reports the damage the victim **actually took**
  (after armor/resistance). If the attacker's main hand holds the scythe, they heal a percentage
  of that. Because the AoE hits are player-attributed, they feed the heal too.
- **Void Shockwave** — `EndUpgradedMaceItem` extends the vanilla `MaceItem` (inheriting the whole
  smash mechanic) and overrides `postHit`. It snapshots the smash condition *before* calling
  `super.postHit(...)` — the vanilla mace resets fall distance in there — then runs the shockwave
  server-side.
- **No mixins are used** — everything is vanilla extension points + Fabric API events, so the mod
  is unlikely to conflict with other mods.

---

## Limitations & things left for you

1. **Not compiled in this workspace.** The environment this project was generated in has no
   network access to `maven.fabricmc.net` / Mojang servers, so `./gradlew build` could not be
   executed here. The code targets the Fabric/Yarn 1.21.1 API precisely and passed an offline
   syntax check + JSON validation, but **run `./gradlew build` yourself** — if a Yarn name
   drifted, the compiler error will point at the exact line.
2. **Config changes need a game restart** — stats are baked into items at registry time.
3. **Ore generation is data-driven, not in the config file.** Tune veins-per-chunk and height in
   `data/ultimate_end_tier/worldgen/placed_feature/endurium_ore.json` and vein size in
   `.../configured_feature/endurium_ore.json`, then rebuild. (Existing chunks won't retro-generate —
   explore new End terrain to find ore.)
4. **Placeholder art** — the included textures are programmer-art placeholders; see the drop-in
   table above.
5. **No recipe-book unlock advancements** — recipes all work, but they don't pop up automatically
   in the recipe book when you pick up ingredients. Add `data/ultimate_end_tier/advancement/recipes/…`
   files later if you want that polish.
6. **Scythe AoE hits pets/villagers too** (teammates are excluded, tamed animals are not) —
   deliberate to keep the check simple; easy to extend the predicate in `EnduriumScytheItem`.
7. **Armor trims work** (the pieces are in `trimmable_armor`), but there is no custom trim
   material for Endurium itself.

### Assumptions made (where the request was ambiguous)
- **Loader**: Fabric was chosen (stated up front); no Forge/NeoForge code is mixed in.
- **Ruby Netherite Sword ability**: the request said "describe it or propose one" — I propose
  **Ender Blink** (aimed teleport on right-click) as an End-themed, clearly functional mechanic.
- The Ruby Netherite Sword stays on the **Netherite tier** (repairs with netherite ingots) since
  it's an upgraded netherite sword; the scythe uses the Endurium tier; the mace follows the
  vanilla mace pattern (no tier) with its own durability/damage values.
- "Stronger than Netherite" armor: +1 armor point per piece, +1 toughness, +0.05 knockback
  resistance, +5 durability multiplier — strong but not game-breaking; all tunable.
