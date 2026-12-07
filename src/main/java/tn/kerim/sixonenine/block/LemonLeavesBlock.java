package tn.kerim.sixonenine.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;

public class LemonLeavesBlock extends LeavesBlock {
    public LemonLeavesBlock() {
        super(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES));
    }
}
