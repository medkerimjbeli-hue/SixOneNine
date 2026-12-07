package tn.kerim.sixonenine.mixin;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import tn.kerim.sixonenine.registry.ModEffects;

@Mixin(PotionEntity.class)
public abstract class PotionEntityMixin {
    @ModifyVariable(
        method = "applySplashPotion(Ljava/lang/Iterable;Lnet/minecraft/entity/Entity;)V",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 0
    )
    private Iterable<StatusEffectInstance> sixonenine$setCustomSplashDurations(Iterable<StatusEffectInstance> effects) {
        List<StatusEffectInstance> adjusted = new ArrayList<>();
        for (StatusEffectInstance effect : effects) {
            if (effect.getEffectType().equals(ModEffects.THARHIRA)) {
                int duration = effect.getDuration();
                // Vanilla splash impact scales durations to 75%. Pre-scale to
                // 2/3 for Tharhira I (15s final) and 4/9 for Tharhira II (60s final).
                int targetDuration = duration <= 20 * 30
                    ? (int) Math.round(duration * (2.0 / 3.0))
                    : (int) Math.round(duration * (4.0 / 9.0));
                adjusted.add(new StatusEffectInstance(ModEffects.THARHIRA, targetDuration, effect.getAmplifier()));
            } else {
                adjusted.add(effect);
            }
        }
        return adjusted;
    }
}
