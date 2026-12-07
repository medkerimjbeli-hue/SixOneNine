package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;
import tn.kerim.sixonenine.block.PepperCropBlock;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModBlocks {
    public static final Block PEPPER_CROP = Registry.register(
        Registries.BLOCK,
        SixOneNine.id("pepper_crop"),
        new PepperCropBlock(AbstractBlock.Settings.copy(Blocks.WHEAT))
    );

    private ModBlocks() {}

    public static void registerBlocks() {
        SixOneNine.LOGGER.info("Registering 619 blocks...");
    }
}
