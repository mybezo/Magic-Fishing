# Changelog

## Unreleased

- **Compressed machines are off by default.** Set `enabled: true` in `compressed.yml` to turn them on (a server whose `compressed.yml` already has `enabled: true` keeps it).
- **Item updater**: Magic Fishing items made by older versions (different lore, old glint, bucket/head fish) are updated to the current version when a player joins or opens an inventory, so old and new items stack and match again in Networks auto crafters and Quantum storage. Rods keep their bait and durability. Networks blueprints that already contain old items must be encoded again once.
- **Machine lore** no longer shows the time, only the energy and the buffer. The status slot of a working machine shows `Producing...` (like the Dust Extractor of Infinity Expansion), without a bar, a percent or a batch; the Magic Aquarium also shows the pellets used. Changing the machine speed never changes the item.
- **Refinery base times** are now 15 s (I), 10 s (II) and 5 s (III). The energy per tick is unchanged.
- The jar is named `SF_MagicFishing-<version>.jar`.
- **Fix**: magic fish are given straight to the inventory (dropped at the player's feet if it is full) instead of flying from the hook, so they can't get lost on the way (e.g. clear-lag). Epic / Legendary fish use the built-in glint (1.20.5+) instead of a hidden enchantment.
- **Fix**: the Magic Fishing Rod can't be used together with another fishing rod in the other hand. Casting is blocked (with a message) while both hands hold a fishing rod, so an enchanted vanilla rod can't be combined with the Magic Rod.
- **Fix**: Networks Grabber (and other cargo that passes no item) no longer crashes on Magic Fishing machines.
- **Fix**: Oil Bucket and Fuel Bucket fish now produce their bucket (Slimefun ids `BUCKET_OF_OIL` / `BUCKET_OF_FUEL`).
- **More Slimefun fish**: the rest of the Slimefun Resources category: Sulfate, Carbon, Silicon, Compressed Carbon, Ferrosilicon, Magnesium Salt, Synthetic Sapphire, Oil Bucket, Carbon Chunk, Raw Carbonado, Synthetic Diamond, Synthetic Emerald, Fuel Bucket and Carbonado (Boosted Uranium, Nether Ice, Enriched Nether Ice, Neptunium and Plutonium are left out).
- **Machine speed** is set in Slimefun's `machine-speed.yml` or with `/sf tick speed` (the Magic Fishing `speed.yml` is replaced and its values are moved once). Every machine has a fixed base time (Refinery I 15 s, II 10 s, III 5 s, Aquarium 180 s) and a speed multiplier, default `1`; the energy per tick follows the speed so the energy per output stays the same, and the base time is not in the lore. Compressed refineries use the speed of their original refinery.
- **Compressed Magic Fish Refinery** (x8 / x16 / x32 / x64), crafted in the Compressor. Same speed as the original; each fish in the input slot is one operation per cycle, up to the multiplier, with energy multiplied by the operations that run. Output is split into valid stacks and only made if it fits. Guide: Magic Fishing > Compressed Items (slot 40). Config: `compressed.yml`.
- **Rod bait holds up to 64 Fish Pellets** (`fishing.max-bait`). Left click the rod with pellets to load as many as fit, right click to load 1. Each fish caught uses 1 pellet, and the lore shows the count (e.g. `Bait: 37/64 Fish Pellet`). Rods baited in 1.0.0-dev.1 keep their 1 bait.

## 1.0.0-dev.1

First public dev snapshot of Magic Fishing.

### 🎣 Fishing
- **Magic Fishing Rod**: one rod for both Minecraft and Slimefun resource fish. It cannot be enchanted (enchanting table, anvil or Slimefun Auto Enchanter).
- **Rod bait**: every cast needs a **Fish Pellet** on the rod. Click the rod with a pellet in your inventory; one bait is used per fish caught. Casting without bait is blocked, which stops auto-fish mods and AFK fishing.
- **Rarity system**: Common, Uncommon, Rare, Epic and Legendary, based on how hard each resource is to obtain or craft.
- **Fair rolls**: category (Minecraft / Slimefun, 50 / 50), then rarity, then a fish. Big families (wool, glass, panes, dyes, flowers, farm crops) count as one fish, then a random color or type is picked.
- **Optional catch minigame**: boss-bar timing challenge, off by default (`minigame.enabled`). Works on Java and Bedrock.

### 🐟 Fish (200+)
- **Minecraft**: ores, logs, leaves, mob drops, all wool / glass / glass panes / dyes, flowers, stone types, ice, nether and end blocks, farm crops, honey, raw fish, Fish Pellet ingredients, Nether Star, Netherite Scrap and more.
- **Slimefun**: dusts, ingots, carat gold, alloys, Hardened Metal, Reinforced Alloy, Blistering Ingots, Magical / Ender Lumps, Heating Coil, Electromagnet, Electric Motor, Plastic Sheet, Uranium.
- Fish are vanilla fish items, so they **stack to 64** on Java and Bedrock. Epic and Legendary fish have an enchant glint.
- The fish's name color matches its output. The lore shows the rarity and catch chance.
- Magic fish can't be eaten, cooked or fed to animals.

### ⚙️ Machines
- **Magic Fish Refinery I / II / III**: turns a fish into its resource every 15 / 8 / 2 seconds. The fish is never consumed.
- **Magic Aquarium**: breeds 2 fish of the same type into a new one, using 16 Fish Pellet per fish (consumed gradually).
- Machine progress is saved and survives restarts.
- Cargo can pull outputs from every machine and insert Fish Pellet into the Aquarium. All machines use the Slimefun energy network.

### 🛠️ Server
- `/mf` commands: `help`, `github`, `give`, `list`, `reload` (`magicfishing.admin` for admin commands).
- Slimefun researches for the pellet, Aqua Core, rod and machines.
- GitHub button in the Magic Fishing guide category.
- Configurable chances, minigame and machine settings, with automatic config migration.

### ⚠️ Known notes
- Dev snapshot: balance may change between versions. Back up your server first.
- Fish from older test builds (bucket / head versions) still work in machines but don't stack with new fish.
