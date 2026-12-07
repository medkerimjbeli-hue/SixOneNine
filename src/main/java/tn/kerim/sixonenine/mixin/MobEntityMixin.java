package tn.kerim.sixonenine.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tn.kerim.sixonenine.registry.ModItems;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {
    @Unique
    private static final double SIXONENINE_KHOMSA_RANGE_SQUARED = 7.0D * 7.0D;

    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void sixonenine$limitKhomsaTargetAcquisition(LivingEntity target, CallbackInfo ci) {
        if (target instanceof PlayerEntity player
            && sixonenine$hasKhomsa(player)
            && ((MobEntity) (Object) this).squaredDistanceTo(player) > SIXONENINE_KHOMSA_RANGE_SQUARED) {
            ci.cancel();
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void sixonenine$clearDistantKhomsaTargets(CallbackInfo ci) {
        MobEntity mob = (MobEntity) (Object) this;
        LivingEntity target = mob.getTarget();

        if (target instanceof PlayerEntity player
            && sixonenine$hasKhomsa(player)
            && mob.squaredDistanceTo(player) > SIXONENINE_KHOMSA_RANGE_SQUARED) {
            mob.setTarget(null);
        }
    }

    @Unique
    private static boolean sixonenine$hasKhomsa(PlayerEntity player) {
        for (ItemStack stack : player.getInventory().main) {
            if (stack.isOf(ModItems.KHOMSA)) {
                return true;
            }
        }

        for (ItemStack stack : player.getInventory().offHand) {
            if (stack.isOf(ModItems.KHOMSA)) {
                return true;
            }
        }

        return false;
    }
}
