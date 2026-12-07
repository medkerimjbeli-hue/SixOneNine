package tn.kerim.sixonenine.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import tn.kerim.sixonenine.registry.ModBlocks;

@Mixin(BrewingStandBlockEntity.class)
public abstract class BrewingStandBlockEntityMixin {
    @Redirect(
        method = "tick",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isOf(Lnet/minecraft/item/Item;)Z")
    )
    private static boolean sixonenine$useSugarAsLemonadeFuel(
        ItemStack stack, Item item, World world, BlockPos pos, BlockState state,
        BrewingStandBlockEntity blockEntity
    ) {
        if (world.getBlockState(pos).isOf(ModBlocks.LEMONADE_MAKER) && item == Items.BLAZE_POWDER) {
            return stack.isOf(Items.SUGAR);
        }
        return stack.isOf(item);
    }

    @Redirect(
        method = "isValid",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isOf(Lnet/minecraft/item/Item;)Z")
    )
    private boolean sixonenine$allowSugarInFuelSlot(ItemStack stack, Item item) {
        if (item != Items.BLAZE_POWDER) return stack.isOf(item);

        BrewingStandBlockEntity stand = (BrewingStandBlockEntity) (Object) this;
        World world = stand.getWorld();
        boolean isLemonadeMaker = world != null
            && world.getBlockState(stand.getPos()).isOf(ModBlocks.LEMONADE_MAKER);

        // Keep vanilla behavior unchanged: vanilla stands take Blaze Powder;
        // only the custom Lemonade Maker accepts Sugar.
        return isLemonadeMaker ? stack.isOf(Items.SUGAR) : stack.isOf(Items.BLAZE_POWDER);
    }
}
