package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;

public final class ModItemGroups {
    public static final ItemGroup SIXONENINE_GROUP = Registry.register(
        Registries.ITEM_GROUP, SixOneNine.id("619"),
        FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.HARISSA))
            .displayName(Text.literal("619"))
            .entries((displayContext, entries) -> {
                entries.add(ModItems.HARISSA);
                entries.add(ModItems.PEPPER);
                entries.add(ModItems.PEPPER_SEEDS);
                entries.add(ModItems.DRIED_PEPPER);
                entries.add(ModItems.CHACHIA);
                entries.add(ModItems.KHOMSA);
                entries.add(ModItems.TABOUNA_DOUGH);
                entries.add(ModItems.TBOUNA_BREAD);
                entries.add(ModItems.TABOUNA_FURNACE);
                entries.add(ModItems.LEMON);
                entries.add(ModItems.LEMON_LEAVES);
                entries.add(ModItems.LEMON_TREE_SAPLING);
                entries.add(ModItems.LEMONADE_MAKER);
            }).build()
    );

    private ModItemGroups() {}

    public static void registerItemGroups() {
        SixOneNine.LOGGER.info("Registering 619 creative tab...");
    }
}
