package tn.kerim.sixonenine.registry;

import java.util.Optional;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.registry.tag.BiomeTags;
import tn.kerim.sixonenine.SixOneNine;

public final class ModWorldGen {
    public static final RegistryKey<ConfiguredFeature<?, ?>> LEMON_TREE =
        RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, SixOneNine.id("lemon_tree"));
    public static final RegistryKey<PlacedFeature> LEMON_TREE_PLACED =
        RegistryKey.of(RegistryKeys.PLACED_FEATURE, SixOneNine.id("lemon_tree"));

    public static final SaplingGenerator LEMON_SAPLING_GENERATOR = new SaplingGenerator(
        "sixonenine_lemon",
        Optional.empty(),
        Optional.of(LEMON_TREE),
        Optional.empty()
    );

    private ModWorldGen() {}

    public static void initialize() {
        BiomeModifications.addFeature(
            BiomeSelectors.tag(BiomeTags.IS_JUNGLE),
            GenerationStep.Feature.VEGETAL_DECORATION,
            LEMON_TREE_PLACED
        );
        SixOneNine.LOGGER.info("Registered lemon trees for jungle biomes.");
    }
}
