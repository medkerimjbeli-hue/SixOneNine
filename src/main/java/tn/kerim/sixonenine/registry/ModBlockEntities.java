package tn.kerim.sixonenine.registry;

import tn.kerim.sixonenine.SixOneNine;
import tn.kerim.sixonenine.block.LemonadeMakerBlockEntity;
import tn.kerim.sixonenine.block.TabounaFurnaceBlockEntity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModBlockEntities {
    public static final BlockEntityType<TabounaFurnaceBlockEntity> TABOUNA_FURNACE = Registry.register(
        Registries.BLOCK_ENTITY_TYPE, SixOneNine.id("tabouna_furnace"),
        FabricBlockEntityTypeBuilder.create(TabounaFurnaceBlockEntity::new, ModBlocks.TABOUNA_FURNACE).build()
    );
    public static final BlockEntityType<LemonadeMakerBlockEntity> LEMONADE_MAKER = Registry.register(
        Registries.BLOCK_ENTITY_TYPE, SixOneNine.id("lemonade_maker"),
        FabricBlockEntityTypeBuilder.create(LemonadeMakerBlockEntity::new, ModBlocks.LEMONADE_MAKER).build()
    );

    private ModBlockEntities() {}

    public static void registerBlockEntities() {
        SixOneNine.LOGGER.info("Registering 619 block entities...");
    }
}
