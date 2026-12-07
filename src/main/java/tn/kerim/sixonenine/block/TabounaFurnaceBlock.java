package tn.kerim.sixonenine.block;

import com.mojang.serialization.MapCodec;
import tn.kerim.sixonenine.registry.ModBlockEntities;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class TabounaFurnaceBlock extends FurnaceBlock {
    public TabounaFurnaceBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends FurnaceBlock> getCodec() {
        return MapCodec.unit(() -> new TabounaFurnaceBlock(AbstractBlock.Settings.copy(Blocks.FURNACE)));
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new TabounaFurnaceBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
        World world, BlockState state, BlockEntityType<T> type
    ) {
        return validateTicker(type, ModBlockEntities.TABOUNA_FURNACE, AbstractFurnaceBlockEntity::tick);
    }
}
