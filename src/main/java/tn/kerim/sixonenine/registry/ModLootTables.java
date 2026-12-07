package tn.kerim.sixonenine.registry;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.block.Blocks;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;

import tn.kerim.sixonenine.registry.ModItems;

/**
 * Adds a small chance for the first pepper seeds to be found while exploring.
 * This keeps pepper farming obtainable in a fresh Survival world.
 */
public final class ModLootTables {
    private ModLootTables() {}

    public static void registerLootTableModifications() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (Blocks.SHORT_GRASS.getLootTableKey().equals(key)) {
                LootPool.Builder pepperSeedPool = LootPool.builder()
                    .with(ItemEntry.builder(ModItems.PEPPER_SEEDS))
                    .conditionally(RandomChanceLootCondition.builder(0.05F));

                tableBuilder.pool(pepperSeedPool);
            }
        });
    }
}
