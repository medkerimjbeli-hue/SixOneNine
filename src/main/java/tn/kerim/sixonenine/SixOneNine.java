package tn.kerim.sixonenine;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import tn.kerim.sixonenine.registry.ModBlockEntities;
import tn.kerim.sixonenine.registry.ModBlocks;
import tn.kerim.sixonenine.registry.ModBrewing;
import tn.kerim.sixonenine.registry.ModEffects;
import tn.kerim.sixonenine.registry.ModItemGroups;
import tn.kerim.sixonenine.registry.ModItems;
import tn.kerim.sixonenine.registry.ModLootTables;
import tn.kerim.sixonenine.registry.ModPotions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SixOneNine implements ModInitializer {
    public static final String MOD_ID = "sixonenine";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModEffects.registerEffects();
        ModBlocks.registerBlocks();
        ModBlockEntities.registerBlockEntities();
        ModItems.registerItems();
        ModPotions.registerPotions();
        ModItemGroups.registerItemGroups();
        ModBrewing.registerBrewingRecipes();
        ModLootTables.registerLootTableModifications();

        LOGGER.info("619 - Minecraft. Spicy yet Fresh!");
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
