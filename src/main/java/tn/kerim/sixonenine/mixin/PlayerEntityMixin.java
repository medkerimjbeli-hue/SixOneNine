package tn.kerim.sixonenine.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import tn.kerim.sixonenine.registry.ModEffects;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
    private void sixonenine$applyTharhiraMiningSpeed(BlockState block, CallbackInfoReturnable<Float> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        StatusEffectInstance tharhira = player.getStatusEffect(ModEffects.THARHIRA);
        if (tharhira != null) {
            // Haste II: 40% faster block breaking.
            cir.setReturnValue(cir.getReturnValue() * 1.40F);
        }
    }
}
