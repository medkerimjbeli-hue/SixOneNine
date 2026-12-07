package tn.kerim.sixonenine.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import tn.kerim.sixonenine.registry.ModEffects;
import tn.kerim.sixonenine.registry.ModItems;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Unique
    private boolean sixonenine$handlingWarmthDamage;

    @Inject(method = "tick", at = @At("TAIL"))
    private void sixonenine$manageWarmthEffect(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        if (player.getWorld().isClient) return;

        boolean wearingChachia = player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.CHACHIA);
        if (wearingChachia) {
            StatusEffectInstance warmth = player.getStatusEffect(ModEffects.WARMTH);
            if (warmth == null || warmth.getDuration() <= 20) {
                player.addStatusEffect(new StatusEffectInstance(ModEffects.WARMTH, 40, 0, true, false, true));
            }
        } else if (player.hasStatusEffect(ModEffects.WARMTH)) {
            player.removeStatusEffect(ModEffects.WARMTH);
        }

        // Tfarchika increases horizontal swimming speed without changing land movement.
        if (player.hasStatusEffect(ModEffects.TFARCHIKA) && player.isTouchingWater() && player.isSwimming()) {
            Vec3d velocity = player.getVelocity();
            player.setVelocity(velocity.x * 1.06D, velocity.y, velocity.z * 1.06D);
        }
    }

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void sixonenine$reduceFreezingDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;

        if (player.hasStatusEffect(ModEffects.TFARCHIKA) && source.isIn(DamageTypeTags.IS_FIRE)) {
            cir.setReturnValue(false);
            return;
        }

        if (sixonenine$handlingWarmthDamage
            || !source.isIn(DamageTypeTags.IS_FREEZING)
            || !player.getEquippedStack(EquipmentSlot.HEAD).isOf(ModItems.CHACHIA)) return;

        sixonenine$handlingWarmthDamage = true;
        try {
            cir.setReturnValue(player.damage(source, amount * 0.25F));
        } finally {
            sixonenine$handlingWarmthDamage = false;
        }
    }

    @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
    private void sixonenine$applyTharhiraMiningSpeed(BlockState block, CallbackInfoReturnable<Float> cir) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        StatusEffectInstance tharhira = player.getStatusEffect(ModEffects.THARHIRA);
        if (tharhira != null) cir.setReturnValue(cir.getReturnValue() * 1.40F);
    }
}
