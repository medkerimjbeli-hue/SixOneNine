package tn.kerim.sixonenine.registry;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.potion.Potions;

public final class ModBrewing {
    private ModBrewing() {}

    public static void registerBrewingRecipes() {
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.WATER, ModItems.DRIED_PEPPER, ModPotions.THARHIRA_I);
            builder.registerPotionRecipe(Potions.AWKWARD, ModItems.HARISSA, ModPotions.THARHIRA_II);
            // Sugar is the fuel in the Lemonade Maker; lemon is the brewing ingredient.
            builder.registerPotionRecipe(Potions.WATER, ModItems.LEMON, ModPotions.LEMONADE);
        });
    }
}
