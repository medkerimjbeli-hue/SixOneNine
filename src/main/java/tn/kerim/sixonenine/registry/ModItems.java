package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModItems {
    public static final Item PEPPER = Registry.register(
        Registries.ITEM,
        SixOneNine.id("pepper"),
        new Item(new Item.Settings().food(
            new FoodComponent.Builder()
                .nutrition(1)
                .saturationModifier(0.25f)
                .statusEffect(new StatusEffectInstance(ModEffects.THARHIRA, 20 * 3), 1.0f)
                .build()
        ))
    );

    public static final Item DRIED_PEPPER = Registry.register(
        Registries.ITEM,
        SixOneNine.id("dried_pepper"),
        new Item(new Item.Settings())
    );

    public static final Item HARISSA = Registry.register(
        Registries.ITEM,
        SixOneNine.id("harissa"),
        new Item(new Item.Settings().food(
            new FoodComponent.Builder()
                .nutrition(6)
                .saturationModifier(2.5f / 12.0f)
                .statusEffect(new StatusEffectInstance(ModEffects.THARHIRA, 20 * 30), 1.0f)
                .build()
        ))
    );

    public static final Item PEPPER_SEEDS = Registry.register(
        Registries.ITEM,
        SixOneNine.id("pepper_seeds"),
        new AliasedBlockItem(ModBlocks.PEPPER_CROP, new Item.Settings())
    );

    private ModItems() {}

    public static void registerItems() {
        SixOneNine.LOGGER.info("Registering 619 items...");
    }
}
