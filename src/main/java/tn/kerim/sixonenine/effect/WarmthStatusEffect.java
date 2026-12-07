package tn.kerim.sixonenine.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

/** Marker effect granted while the player wears the Chachia. */
public class WarmthStatusEffect extends StatusEffect {
    public WarmthStatusEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0xD94B32);
    }
}
