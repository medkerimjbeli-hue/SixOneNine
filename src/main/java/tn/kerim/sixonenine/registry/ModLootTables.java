package tn.kerim.sixonenine.registry;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;

/**
 * Makes Pepper Seeds obtainable in a fresh Survival world.
 */
public final class ModLootTables {
    private ModLootTables() {}

    public static void registerLootTableModifications() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            String namespace = key.getValue().getNamespace();
            String path = key.getValue().getPath();

            // Match the actual vanilla loot-table identifiers directly.
            // This avoids relying on Block loot-key object identity.
            boolean isGrassLootTable = "minecraft".equals(namespace)
                && ("blocks/short_grass".equals(path) || "blocks/tall_grass".equals(path));

            if (isGrassLootTable) {
                LootPool.Builder pepperSeedPool = LootPool.builder()
                    .with(ItemEntry.builder(ModItems.PEPPER_SEEDS))
                    .conditionally(RandomChanceLootCondition.builder(0.10F));

                tableBuilder.pool(pepperSeedPool);

                tn.kerim.sixonenine.SixOneNine.LOGGER.info(
                    "Pepper Seeds added to Survival loot table: {}", key.getValue()
                );
            }
        });
    }
}
