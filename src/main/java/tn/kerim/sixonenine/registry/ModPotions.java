package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public final class ModPotions {
    public static final RegistryEntry<Potion> THARHIRA_I = Registry.registerReference(
        Registries.POTION, SixOneNine.id("tharhira_i"),
        new Potion(new StatusEffectInstance(ModEffects.THARHIRA, 20 * 30))
    );
    public static final RegistryEntry<Potion> THARHIRA_II = Registry.registerReference(
        Registries.POTION, SixOneNine.id("tharhira_ii"),
        new Potion(new StatusEffectInstance(ModEffects.THARHIRA, 20 * 60 * 3))
    );
    public static final RegistryEntry<Potion> LEMONADE = Registry.registerReference(
        Registries.POTION, SixOneNine.id("lemonade"),
        new Potion(new StatusEffectInstance(ModEffects.TFARCHIKA, 20 * 60 * 3))
    );

    private ModPotions() {}

    public static void registerPotions() {
        SixOneNine.LOGGER.info("Registering 619 potions...");
    }
}
