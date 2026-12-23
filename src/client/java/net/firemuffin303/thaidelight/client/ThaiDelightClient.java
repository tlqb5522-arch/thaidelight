package net.firemuffin303.thaidelight.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.client.sceens.MortarScreen;
import net.firemuffin303.thaidelight.common.block.cauldron.FermentedFishCauldronBlock;
import net.firemuffin303.thaidelight.common.registry.ModBlocks;
import net.firemuffin303.thaidelight.common.registry.ModEntityTypes;
import net.firemuffin303.thaidelight.common.registry.ModMenuType;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class ThaiDelightClient implements ClientModInitializer {
    private static final int DEFAULT_FOLIAGE = 0xFF48B518;

    // Lá sầu riêng và lá xoài nhuộm theo màu lá của quần xã
    private static final BlockTintSource FOLIAGE = new BlockTintSource() {
        @Override
        public int color(BlockState state) {
            return DEFAULT_FOLIAGE;
        }

        @Override
        public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
            return BiomeColors.getAverageFoliageColor(level, pos);
        }
    };

    // Vạc mắm cá lúc mới đổ cá vẫn là màu nước
    private static final BlockTintSource FERMENTED_FISH_WATER = new BlockTintSource() {
        @Override
        public int color(BlockState state) {
            return -1;
        }

        @Override
        public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
            return state.getValue(FermentedFishCauldronBlock.FERMENT) == 0 ? BiomeColors.getAverageWaterColor(level, pos) : -1;
        }
    };

    @Override
    public void onInitializeClient() {
        net.minecraft.client.gui.screens.MenuScreens.register((net.minecraft.core.WritableRegistry<net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?, ?>>) net.minecraft.client.core.registries.BuiltInClientRegistries.MENU_SCREEN, ModMenuType.MORTAR, MortarScreen::new);

        BlockColorRegistry.register(List.of(FOLIAGE), ModBlocks.DURIAN_LEAVES.get(), ModBlocks.MANGO_LEAVES.get());
        BlockColorRegistry.register(List.of(FERMENTED_FISH_WATER), ModBlocks.FERMENTED_FISH_CAULDRON.get());

        boat("durian", ModEntityTypes.DURIAN_BOAT, ModEntityTypes.DURIAN_CHEST_BOAT);
        boat("mango", ModEntityTypes.MANGO_BOAT, ModEntityTypes.MANGO_CHEST_BOAT);
        boat("coconut", ModEntityTypes.COCONUT_BOAT, ModEntityTypes.COCONUT_CHEST_BOAT);
    }

    // Ảnh thuyền lấy theo tên lớp mô hình: textures/entity/boat/<gỗ>.png, textures/entity/chest_boat/<gỗ>.png
    private static void boat(String wood, EntityType<? extends AbstractBoat> boat, EntityType<? extends AbstractBoat> chestBoat) {
        ModelLayerLocation boatLayer = new ModelLayerLocation(ThaiDelight.modid("boat/" + wood), "main");
        ModelLayerLocation chestLayer = new ModelLayerLocation(ThaiDelight.modid("chest_boat/" + wood), "main");
        ModelLayerRegistry.registerModelLayer(boatLayer, BoatModel::createBoatModel);
        ModelLayerRegistry.registerModelLayer(chestLayer, BoatModel::createChestBoatModel);
        net.minecraft.client.renderer.entity.EntityRenderers.register(net.minecraft.client.core.registries.BuiltInClientRegistries.ENTITY_RENDERER, boat, context -> new BoatRenderer(context, boatLayer));
        net.minecraft.client.renderer.entity.EntityRenderers.register(net.minecraft.client.core.registries.BuiltInClientRegistries.ENTITY_RENDERER, chestBoat, context -> new BoatRenderer(context, chestLayer));
    }
}
