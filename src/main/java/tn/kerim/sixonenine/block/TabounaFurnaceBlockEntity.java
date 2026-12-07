package tn.kerim.sixonenine.block;

import tn.kerim.sixonenine.registry.ModBlockEntities;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.FurnaceScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.recipe.RecipeType;

public class TabounaFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    public TabounaFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.TABOUNA_FURNACE, pos, state, RecipeType.SMELTING);
    }

    @Override
    protected Text getContainerName() {
        return Text.translatable("container.sixonenine.tabouna_furnace");
    }

    @Override
    protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
        return new FurnaceScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }
}
