package tn.kerim.sixonenine.effect;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import tn.kerim.sixonenine.SixOneNine;

/**
 * Tharhira combines Speed III and Haste II while remaining one visible effect
 * in the player's HUD. Movement and attack speed are supplied by attributes;
 * block-breaking speed is handled by PlayerEntityMixin.
 */
public class TharhiraStatusEffect extends StatusEffect {
    public TharhiraStatusEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0xE85D24);

        // Speed III: +60% movement speed.
        addAttributeModifier(
            EntityAttributes.GENERIC_MOVEMENT_SPEED,
            SixOneNine.id("tharhira_speed"),
            0.60,
            EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
        );

        // Haste II: +20% attack speed. Mining speed is boosted in the player mixin.
        addAttributeModifier(
            EntityAttributes.GENERIC_ATTACK_SPEED,
            SixOneNine.id("tharhira_attack_speed"),
            0.20,
            EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
        );
    }
}
