package tn.kerim.sixonenine.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.SaplingGenerator;

public class LemonTreeSaplingBlock extends SaplingBlock {
    public LemonTreeSaplingBlock(SaplingGenerator generator) {
        super(generator, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING));
    }
}
