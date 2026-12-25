package net.firemuffin303.thaidelight;

import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.entity.EntityTypes;
import net.fabricmc.api.ModInitializer;
import net.firemuffin303.thaidelight.util.api.DirectionalBonemeal;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.LandPathTypeRegistry;
import net.firemuffin303.thaidelight.common.registry.*;
import net.firemuffin303.thaidelight.util.registry.RegistryHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.food.VillagerFood;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Điểm vào của mod (gộp ThaiDelightCommon, ThaiDelightFabric và TDFabricEvents của bản gốc).
 * Đợt 1 của bản port 26.3: cây trồng, cây gỗ, món ăn, cối giã, bao tải, vạc.
 */
public class ThaiDelight implements ModInitializer {
    public static final String MOD_ID = "muffins_thaidelight";

    public static Identifier modid(String id) {
        return Identifier.fromNamespaceAndPath(MOD_ID, id);
    }

    @Override
    public void onInitialize() {
        ModSoundEvents.init();
        ModBlockStateProviderTypes.init();
        ModFeatures.init();
        ModTreeDecoratorTypes.init();
        ModMobEffects.init();
        ModMenuType.init();
        ModBlockSetTypes.init();
        ModBlocks.init();
        ModEntityTypes.init();
        ModItems.init();
        ModRecipes.init();

        ModCauldronInteraction.init();
        ModDispenserBehavior.init();
        ModAttachments.init();

        registerItemComponents();
        registerStrippable();
        registerDirectionalBonemeal();
        registerVanillaCauldronHooks();
        registerFlammable();
        registerBlockEntityBlocks();
        worldGeneration();
        modifyLootTables();

        LandPathTypeRegistry.register(ModBlocks.LIME_PLANT.get(), PathType.DAMAGING, PathType.DAMAGING_IN_NEIGHBOR);
    }

    // Bảng gỗ, bảng treo và tủ dùng BlockEntityType vanilla/FD có sẵn
    private static void registerBlockEntityBlocks() {
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.DURIAN_SIGN.get());
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.DURIAN_WALL_SIGN.get());
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.MANGO_SIGN.get());
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.MANGO_WALL_SIGN.get());
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.COCONUT_SIGN.get());
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.COCONUT_WALL_SIGN.get());
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.DURIAN_HANGING_SIGN.get());
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.DURIAN_WALL_HANGING_SIGN.get());
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.MANGO_HANGING_SIGN.get());
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.MANGO_WALL_HANGING_SIGN.get());
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.COCONUT_HANGING_SIGN.get());
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.COCONUT_WALL_HANGING_SIGN.get());
        ModBlocks.CABINET.forEach(cabinet -> vectorwing.farmersdelight.common.registry.ModBlockEntityTypes.CABINET.get().addValidBlock(cabinet.get()));
    }

    // Nhiên liệu, phân trộn và thức ăn dân làng giờ là thành phần (component) của vật phẩm
    private static void registerItemComponents() {
        Map<RegistryHolder<Item>, Integer> fuel = new HashMap<>();
        fuel.put(ModItems.DURIAN_PEEL, 200);
        fuel.put(ModItems.DURIAN_PEEL_BLOCK, 1800);
        fuel.put(ModItems.COCONUT_LEAF_BLOCK, 4001);
        fuel.put(ModItems.PAPAYA_LEAVES, 100);
        fuel.put(ModItems.DURIAN_CABINET, 300);
        fuel.put(ModItems.MANGO_CABINET, 300);
        fuel.put(ModItems.COCONUT_CABINET, 300);

        Set<RegistryHolder<Item>> villagerFood = Set.of(ModItems.LIME, ModItems.PEPPER, ModItems.PAPAYA, ModItems.RAW_PAPAYA,
                ModItems.DURIAN_PULP, ModItems.BASIL, ModItems.COCONUT_SLICE);

        DefaultItemComponentEvents.MODIFY.register(context -> {
            fuel.forEach((item, burnTime) -> context.modify(item.get(), builder -> builder.set(DataComponents.COOKING_FUEL,
                    new CookingFuel(new ResolvableInt.Constant(burnTime), ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)))));
            context.modify(ModItems.PEPPER_SEED.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW)));
            context.modify(ModItems.PAPAYA_LEAVES.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW)));
            context.modify(ModItems.LIME_SAPLING.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW)));
            context.modify(ModItems.PAPAYA_SAPLING.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW)));
            context.modify(ModItems.PEPPER.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));
            context.modify(ModItems.LIME.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));
            context.modify(ModItems.GREEN_MANGO.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));
            context.modify(ModItems.RAW_PAPAYA.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));
            context.modify(ModItems.PAPAYA.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)));
            context.modify(ModItems.SLICED_LIME.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM)));
            context.modify(ModItems.RAW_PAPAYA_SLICE.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM)));
            context.modify(ModItems.SLICED_PAPAYA.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM)));
            context.modify(ModItems.PAPAYA_LOG.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));
            context.modify(ModItems.STRIPPED_PAPAYA_LOG.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));
            context.modify(ModItems.PAPAYA_WOOD.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));
            context.modify(ModItems.STRIPPED_PAPAYA_WOOD.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));
            context.modify(ModItems.DURIAN_PEEL.get(), builder -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)));
            villagerFood.forEach(item -> context.modify(item.get(), builder -> builder.set(DataComponents.VILLAGER_FOOD, new VillagerFood(1))));
        });
    }

    // Lột vỏ gỗ bằng rìu (thay StrippableBlockRegistry)
    private static void registerStrippable() {
        Map<Block, Block> strip = Map.of(
                ModBlocks.PAPAYA_LOG.get(), ModBlocks.STRIPPED_PAPAYA_LOG.get(),
                ModBlocks.PAPAYA_WOOD.get(), ModBlocks.STRIPPED_PAPAYA_WOOD.get(),
                ModBlocks.DURIAN_LOG.get(), ModBlocks.STRIPPED_DURIAN_LOG.get(),
                ModBlocks.DURIAN_WOOD.get(), ModBlocks.STRIPPED_DURIAN_WOOD.get(),
                ModBlocks.MANGO_LOG.get(), ModBlocks.STRIPPED_MANGO_LOG.get(),
                ModBlocks.MANGO_WOOD.get(), ModBlocks.STRIPPED_MANGO_WOOD.get(),
                ModBlocks.COCONUT_LOG.get(), ModBlocks.STRIPPED_COCONUT_LOG.get(),
                ModBlocks.COCONUT_WOOD.get(), ModBlocks.STRIPPED_COCONUT_WOOD.get());
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(ItemTags.AXES)) {
                return InteractionResult.PASS;
            }
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            Block stripped = strip.get(state.getBlock());
            if (stripped == null) {
                return InteractionResult.PASS;
            }
            if (!level.isClientSide()) {
                level.setBlock(pos, stripped.withPropertiesOf(state), 11);
                stack.hurtAndBreak(1, player, hand);
            }
            level.playSound(player, pos, SoundEvents.AXE_STRIP.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
            return InteractionResult.SUCCESS;
        });
    }

    // Bột xương lên khối DirectionalBonemeal (thân đu đủ): dùng mặt được bấm (thay mixin BoneMealItem của Muffin's API)
    private static void registerDirectionalBonemeal() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(net.minecraft.world.item.Items.BONE_MEAL)) {
                return InteractionResult.PASS;
            }
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            if (!(state.getBlock() instanceof DirectionalBonemeal bonemealable)
                    || !bonemealable.isValidBonemealTarget(level, pos, state, hit.getDirection(), level.isClientSide())) {
                return InteractionResult.PASS;
            }
            if (level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                if (bonemealable.isBonemealSuccess(level, level.getRandom(), pos, state, hit.getDirection())) {
                    bonemealable.performBonemeal(serverLevel, level.getRandom(), pos, state, hit.getDirection());
                }
                stack.consume(1, player);
                level.levelEvent(1505, pos, 15);
            }
            return InteractionResult.SUCCESS;
        });
    }

    // Thay mixin AbstractCauldronBlock: dừa vào vạc trống thành vạc dừa, cá sống vào vạc nước thành vạc mắm cá
    private static void registerVanillaCauldronHooks() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            ItemStack stack = player.getItemInHand(hand);
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            if (state.is(Blocks.CAULDRON) && stack.is(ModTags.COCONUT)) {
                return ModCauldronInteraction.SET_COCONUT_CAULDRON.interact(state, level, pos, player, hand, stack);
            }
            if (state.is(Blocks.WATER_CAULDRON) && stack.is(ModTags.COMMON_RAW_FISHES)) {
                return ModCauldronInteraction.MAKE_FERMENTED_FISH.interact(state, level, pos, player, hand, stack);
            }
            return InteractionResult.PASS;
        });
    }

    private static void registerFlammable() {
        FlammableBlockRegistry fire = FlammableBlockRegistry.getDefaultInstance();
        for (String wood : new String[]{"durian", "mango", "coconut", "papaya"}) {
            for (String part : new String[]{"_log", "_wood"}) {
                fire.add(block(wood + part), 5, 5);
                fire.add(block("stripped_" + wood + part), 5, 5);
            }
        }
        for (String wood : new String[]{"durian", "mango", "coconut"}) {
            for (String part : new String[]{"_planks", "_stairs", "_slab", "_fence", "_fence_gate"}) {
                fire.add(block(wood + part), 5, 20);
            }
        }
        fire.add(ModBlocks.DURIAN_LEAVES.get(), 30, 60);
        fire.add(ModBlocks.MANGO_LEAVES.get(), 30, 60);
        fire.add(ModBlocks.PAPAYA_LEAVES.get(), 30, 60);
        fire.add(ModBlocks.WALL_PAPAYA_LEAVES.get(), 30, 60);
        fire.add(ModBlocks.PAPAYA_LEAVES_STEM.get(), 30, 60);
        fire.add(ModBlocks.COCONUT_LEAF.get(), 30, 60);
        fire.add(ModBlocks.COCONUT_LEAF_END.get(), 30, 60);
        fire.add(ModBlocks.BUDDING_COCONUT_LEAF.get(), 30, 60);
        fire.add(ModBlocks.COCONUT_LEAF_BLOCK.get(), 30, 60);
        fire.add(ModBlocks.COCONUT_LEAF_CARPET.get(), 60, 20);
        fire.add(ModBlocks.DURIAN_PEEL_BLOCK.get(), 5, 20);
        fire.add(ModBlocks.DURIAN_FLOWER.get(), 60, 100);
        fire.add(ModBlocks.PAPAYA_FLOWER.get(), 60, 100);
        fire.add(ModBlocks.WALL_PAPAYA_FLOWER.get(), 60, 100);
        fire.add(ModBlocks.BUDDING_PAPAYA_FLOWER.get(), 60, 100);
        fire.add(ModBlocks.BUTTERFLY_PEA_WALL.get(), 60, 100);
        fire.add(ModBlocks.LIME_PLANT.get(), 60, 100);
    }

    private static Block block(String id) {
        return net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(modid(id));
    }

    private static void worldGeneration() {
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.LIME_TREE_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.PATCH_LIME_BUSH);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.PEPPER_TREE_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.PATCH_WILD_PEPPER);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.PAPAYA_TREE_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.TREES_PAPAYA);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.DURIAN_TREE_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.TREES_DURIAN);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.TREES_DURIAN_SPARSE_JUNGLE);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.MANGO_TREE_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.TREES_MANGO);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.COCONUT_TREE_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.TREES_COCONUT);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.WILD_BASIL_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.PATCH_WILD_BASIL);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.BUTTERFLY_PEA_BIOMES), GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.PATCH_BUTTERFLY_PEA);
    }

    // Thêm đồ Thái vào rương làng, hầm mỏ bỏ hoang, tiền đồn cướp
    private static void modifyLootTables() {
        Set<ResourceKey<LootTable>> chests = Set.of(
                BuiltInLootTables.VILLAGE_PLAINS_HOUSE, BuiltInLootTables.VILLAGE_SAVANNA_HOUSE, BuiltInLootTables.VILLAGE_SNOWY_HOUSE,
                BuiltInLootTables.VILLAGE_TAIGA_HOUSE, BuiltInLootTables.VILLAGE_DESERT_HOUSE,
                BuiltInLootTables.ABANDONED_MINESHAFT, BuiltInLootTables.PILLAGER_OUTPOST);
        LootTableEvents.MODIFY.register((key, builder, source, registries) -> {
            if (chests.contains(key) && source.isBuiltin()) {
                Identifier inject = modid("inject/" + key.identifier().getPath());
                builder.withPool(net.minecraft.world.level.storage.loot.LootPool.lootPool().add(NestedLootTable.lootTableReference(registries.getOrThrow(ResourceKey.create(Registries.LOOT_TABLE, inject)))));
            }
        });
    }
}
