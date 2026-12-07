# SixOneNine

**Minecraft. Spicy yet Fresh.**

SixOneNine is a Fabric mod for **Minecraft 1.21.1** that brings Tunisian-inspired food, farming, traditions, and culture into Minecraft.

## Development build

- **Mod ID:** `sixonenine`
- **Minecraft:** `1.21.1`
- **Mod loader:** Fabric
- **Java:** 21 or newer
- **Project version:** `0.1.0`

## Features

### Pepper farming

- Plant **Pepper Seeds** on farmland.
- Pepper crops grow through eight stages, like vanilla wheat.
- Breaking an immature crop drops **1 Pepper Seed**.
- Harvesting a fully grown crop drops **1–3 Peppers** and **3–5 Pepper Seeds**.

### Food

| Item | Hunger restored | Saturation | Tharhira duration |
|---|---:|---:|---:|
| Pepper | 0.5 hunger points (¼ hunger bar) | 0.5 | 3 seconds |
| Harissa | 6 hunger points (3 hunger bars) | 2.5 | 30 seconds |
| Tbouna Bread | 9 hunger points (4½ hunger bars) | 10 | — |

### Tabouna cooking

The Tabouna cooking system is implemented, including its dough, custom furnace, and finished bread.

- Craft **3 Tabouna Dough** with 1 Wheat, 1 Egg, and 1 Water Bucket in a shapeless recipe. The empty bucket is returned.
- Craft the **Tabouna Furnace** with 8 individual Bricks in this pattern:

  ```text
  B B B
  B   B
  B B B
  ```

  `B` = Brick
- Use the Tabouna Furnace like a regular furnace: put dough in the input slot and fuel in the fuel slot.
- Cook **1 Tabouna Dough** to obtain **1 Tbouna Bread**. Cooking time: 200 ticks (10 seconds).
- The furnace has its own textures and lit appearance, and is mineable with a pickaxe.
- Tbouna Bread restores 9 hunger points and 10 saturation points (vanilla Bread restores 5 hunger points and 6 saturation points).

### Processing and crafting

- Smelt **1 Pepper** in a vanilla furnace to obtain **1 Dried Pepper**. Cooking time: 200 ticks (10 seconds).
- Craft **1 Harissa** with **2 Dried Peppers** and **1 Bowl** in a shapeless crafting recipe.

### Tharhira effect

Tharhira is one custom beneficial status effect that combines:

- **Speed III** movement speed bonus.
- **Haste II** mining and attack speed bonuses.

The effect appears as one status effect in the HUD rather than separate Speed and Haste entries.

### Chachia and Warmth

The **Chachia** is a traditional Tunisian-inspired helmet.

- **Recipe:** 5 Red Wool and 1 Dried Pepper.
- **Armor points:** 3
- **Durability:** 165 (same as an Iron Helmet)
- **Enchantability:** 15
- Supports standard helmet enchantments through enchanting tables and anvils, subject to vanilla enchantment restrictions.
- Wearing the Chachia continuously grants **Warmth**.
- Warmth reduces freezing damage by **75%**.

### Khomsa

The **Khomsa** is a Tunisian-inspired protective hand amulet.

- **Recipe:** 4 Lapis Lazuli, 4 Glass Blocks, and 1 Ender Pearl.

  ```text
  L G L
  G E G
  L G L
  ```

  - `L` = Lapis Lazuli
  - `G` = Glass Block
  - `E` = Ender Pearl
- While a Khomsa is carried in the player's inventory or offhand, vanilla mobs cannot acquire or retain that player as a target from more than **7 blocks** away.
- The effect applies from any inventory slot; the Khomsa does not need to be held.
- Moving or dropping the Khomsa out of the inventory disables its protection.

### Brewing

| Potion | Brewing base | Ingredient | Duration | Splash impact duration |
|---|---|---|---:|---:|
| Tharhira I | Water Bottle | Dried Pepper | 30 seconds | 15 seconds |
| Tharhira II | Awkward Potion | Harissa | 3 minutes | 1 minute |

Gunpowder and Dragon's Breath use the normal vanilla brewing conversions for splash and lingering potions.

### The Lemon Era

The Lemon Era adds a jungle fruit, a new tree, and a dedicated lemonade brewing station.

- **Lemons** are edible items dropped by Lemon Tree leaves at a rate comparable to vanilla apple drops.
- **Lemon Trees** are oak-shaped trees with custom Lemon Leaves. They generate naturally in jungle biomes.
- **Lemon Tree Saplings** drop from leaves and can be planted to grow new Lemon Trees.
- **Lemonade Maker** is a custom brewing-stand-style block with the familiar three-bottle brewing interface.
- **Sugar** replaces Blaze Powder as the fuel in the Lemonade Maker.
- Brew **Water Bottles** with a **Lemon** while supplying **Sugar** as fuel to make Lemonade.
- **Lemonade** grants the custom beneficial **Tfarchika** effect for **3 minutes**.
- **Tfarchika** prevents fire damage and increases horizontal swimming speed while the player is swimming.

The Lemon Era implementation is on the `chatgpt/lemon-era` development branch and is awaiting a local Gradle build and in-game verification.

## Installation

SixOneNine is currently under development. A public playable JAR release is not available yet.

## Build from source

Requirements: Java 21 and the included Gradle Wrapper.

**Windows:**

```powershell
.\gradlew.bat build
```

**Linux / macOS:**

```bash
./gradlew build
```

The built mod JAR is generated in `build/libs/`. Use the regular mod JAR, not the `-sources` or `-dev` artifact, when distributing the mod.

## Compatibility

- Minecraft 1.21.1
- Fabric Loader 0.20.1 or newer
- Fabric API for Minecraft 1.21.1
- Java 21 or newer

## Project status

The pepper, food, Tharhira brewing, Chachia, Khomsa, and complete Tabouna cooking systems are implemented. The Lemon Era code is now staged on its development branch and requires a Gradle build and in-game testing before being considered release-ready.

This is an active development project. Please report bugs with the Minecraft version, Fabric Loader/Fabric API versions, `latest.log`, and clear reproduction steps.
