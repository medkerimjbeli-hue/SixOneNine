package tn.kerim.sixonenine.block;

import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemConvertible;
import net.minecraft.block.AbstractBlock;

import tn.kerim.sixonenine.registry.ModItems;

public class PepperCropBlock extends CropBlock {
    public PepperCropBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    protected ItemConvertible getSeedsItem() {
        return ModItems.PEPPER_SEEDS;
    }
}
