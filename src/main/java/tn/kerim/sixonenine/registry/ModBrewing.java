package tn.kerim.sixonenine.registry;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.potion.Potions;

public final class ModBrewing {
    private ModBrewing() {}

    public static void registerBrewingRecipes() {
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            // Tharhira I: Dried Pepper + Water Bottle = 30-second potion.
            builder.registerPotionRecipe(Potions.WATER, ModItems.DRIED_PEPPER, ModPotions.THARHIRA_I);

            // Tharhira II: Harissa + Awkward Potion = 3-minute potion.
            builder.registerPotionRecipe(Potions.AWKWARD, ModItems.HARISSA, ModPotions.THARHIRA_II);
        });
    }
}
