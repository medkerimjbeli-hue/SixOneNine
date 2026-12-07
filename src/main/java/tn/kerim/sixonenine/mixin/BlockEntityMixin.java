package tn.kerim.sixonenine.mixin;

import net.minecraft.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tn.kerim.sixonenine.block.LemonadeMakerBlockEntity;
import tn.kerim.sixonenine.registry.ModBlocks;

/**
 * BrewingStandBlockEntity's vanilla constructor validates against the vanilla
 * brewing-stand type before our subclass can expose its registered custom type.
 * The custom type is registered for LEMONADE_MAKER, so skip only that premature
 * vanilla validation. Normal chunk/type validation uses our overridden getType().
 */
@Mixin(BlockEntity.class)
public abstract class BlockEntityMixin {
    @Inject(method = "validateSupports", at = @At("HEAD"), cancellable = true)
    private void sixonenine$allowCustomLemonadeMaker(CallbackInfo ci) {
        BlockEntity self = (BlockEntity) (Object) this;
        if (self instanceof LemonadeMakerBlockEntity
                && self.getCachedState().isOf(ModBlocks.LEMONADE_MAKER)) {
            ci.cancel();
        }
    }
}
