package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;
import tn.kerim.sixonenine.block.PepperCropBlock;
import tn.kerim.sixonenine.block.TabounaFurnaceBlock;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModBlocks {
    public static final Block PEPPER_CROP = Registry.register(
        Registries.BLOCK,
        SixOneNine.id("pepper_crop"),
        new PepperCropBlock(AbstractBlock.Settings.copy(Blocks.WHEAT))
    );

    public static final Block TABOUNA_FURNACE = Registry.register(
        Registries.BLOCK,
        SixOneNine.id("tabouna_furnace"),
        new TabounaFurnaceBlock(
            AbstractBlock.Settings.copy(Blocks.BLAST_FURNACE)
                .strength(3.5F, 3.5F)
                .requiresTool()
                .luminance(state -> state.get(FurnaceBlock.LIT) ? 13 : 0)
        )
    );

    private ModBlocks() {}

    public static void registerBlocks() {
        SixOneNine.LOGGER.info("Registering 619 blocks...");
    }
}
