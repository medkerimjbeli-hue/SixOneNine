package tn.kerim.sixonenine.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import tn.kerim.sixonenine.registry.ModBlockEntities;

public class LemonadeMakerBlock extends BrewingStandBlock {
    public LemonadeMakerBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    public MapCodec<BrewingStandBlock> getCodec() {
        return MapCodec.unit(() -> new LemonadeMakerBlock(AbstractBlock.Settings.copy(Blocks.BREWING_STAND)));
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new LemonadeMakerBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
        World world, BlockState state, BlockEntityType<T> type
    ) {
        return validateTicker(type, ModBlockEntities.LEMONADE_MAKER, BrewingStandBlockEntity::tick);
    }
}
