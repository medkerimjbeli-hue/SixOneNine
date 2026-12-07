package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;

import java.util.List;
import java.util.Map;

public final class ModItems {
    private static final RegistryEntry<ArmorMaterial> CHACHIA_MATERIAL = Registry.registerReference(
        Registries.ARMOR_MATERIAL, SixOneNine.id("chachia"),
        new ArmorMaterial(
            Map.of(ArmorItem.Type.HELMET, 3), 15,
            SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
            () -> Ingredient.ofItems(Items.RED_WOOL),
            List.of(new ArmorMaterial.Layer(SixOneNine.id("chachia"))), 0.0F, 0.0F
        )
    );

    public static final Item CHACHIA = Registry.register(
        Registries.ITEM, SixOneNine.id("chachia"),
        new ArmorItem(CHACHIA_MATERIAL, ArmorItem.Type.HELMET, new Item.Settings().maxDamage(165))
    );
    public static final Item KHOMSA = Registry.register(
        Registries.ITEM, SixOneNine.id("khomsa"), new Item(new Item.Settings())
    );
    public static final Item PEPPER = Registry.register(
        Registries.ITEM, SixOneNine.id("pepper"),
        new Item(new Item.Settings().food(new FoodComponent.Builder()
            .nutrition(1).saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(ModEffects.THARHIRA, 20 * 3), 1.0f).build()))
    );
    public static final Item DRIED_PEPPER = Registry.register(
        Registries.ITEM, SixOneNine.id("dried_pepper"), new Item(new Item.Settings())
    );
    public static final Item HARISSA = Registry.register(
        Registries.ITEM, SixOneNine.id("harissa"),
        new Item(new Item.Settings().food(new FoodComponent.Builder()
            .nutrition(6).saturationModifier(2.5f / 12.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.THARHIRA, 20 * 30), 1.0f).build()))
    );
    public static final Item TABOUNA_DOUGH = Registry.register(
        Registries.ITEM, SixOneNine.id("tabouna_dough"), new Item(new Item.Settings())
    );
    public static final Item TBOUNA_BREAD = Registry.register(
        Registries.ITEM, SixOneNine.id("tbouna_bread"),
        new Item(new Item.Settings().food(new FoodComponent.Builder()
            .nutrition(9).saturationModifier(0.56F).build()))
    );
    public static final Item TABOUNA_FURNACE = Registry.register(
        Registries.ITEM, SixOneNine.id("tabouna_furnace"),
        new BlockItem(ModBlocks.TABOUNA_FURNACE, new Item.Settings())
    );
    public static final Item PEPPER_SEEDS = Registry.register(
        Registries.ITEM, SixOneNine.id("pepper_seeds"),
        new AliasedBlockItem(ModBlocks.PEPPER_CROP, new Item.Settings())
    );

    public static final Item LEMON = Registry.register(
        Registries.ITEM, SixOneNine.id("lemon"),
        new Item(new Item.Settings().food(new FoodComponent.Builder()
            .nutrition(3).saturationModifier(0.3F).build()))
    );
    public static final Item LEMON_LEAVES = Registry.register(
        Registries.ITEM, SixOneNine.id("lemon_leaves"),
        new BlockItem(ModBlocks.LEMON_LEAVES, new Item.Settings())
    );
    public static final Item LEMON_TREE_SAPLING = Registry.register(
        Registries.ITEM, SixOneNine.id("lemon_tree_sapling"),
        new BlockItem(ModBlocks.LEMON_TREE_SAPLING, new Item.Settings())
    );
    public static final Item LEMONADE_MAKER = Registry.register(
        Registries.ITEM, SixOneNine.id("lemonade_maker"),
        new BlockItem(ModBlocks.LEMONADE_MAKER, new Item.Settings())
    );

    private ModItems() {}

    public static void registerItems() {
        SixOneNine.LOGGER.info("Registering 619 items...");
    }
}
