package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;
import tn.kerim.sixonenine.effect.TharhiraStatusEffect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public final class ModEffects {
    public static final RegistryEntry<StatusEffect> THARHIRA = Registry.registerReference(
        Registries.STATUS_EFFECT,
        SixOneNine.id("tharhira"),
        new TharhiraStatusEffect()
    );

    private ModEffects() {}

    public static void registerEffects() {
        SixOneNine.LOGGER.info("Registering 619 status effects...");
    }
}
