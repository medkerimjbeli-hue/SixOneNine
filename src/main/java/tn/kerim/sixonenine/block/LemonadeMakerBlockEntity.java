package tn.kerim.sixonenine.block;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import tn.kerim.sixonenine.registry.ModBlockEntities;

public class LemonadeMakerBlockEntity extends BrewingStandBlockEntity {
    public LemonadeMakerBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    // Brewing inventory/logic is vanilla, but this block entity must identify
    // itself as the custom type so chunk validation and the block ticker match.
    @Override
    public BlockEntityType<?> getType() {
        return ModBlockEntities.LEMONADE_MAKER;
    }

    @Override
    protected Text getContainerName() {
        return Text.translatable("container.sixonenine.lemonade_maker");
    }
}
