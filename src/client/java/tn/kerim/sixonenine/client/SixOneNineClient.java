package tn.kerim.sixonenine.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;
import tn.kerim.sixonenine.registry.ModBlocks;

public class SixOneNineClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Crop textures use transparent pixels; cutout prevents the black quads.
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PEPPER_CROP, RenderLayer.getCutout());
    }
}
