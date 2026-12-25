package net.firemuffin303.thaidelight.common.registry;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.item.*;
import net.firemuffin303.thaidelight.common.item.vegetations.CoconutItem;
import net.firemuffin303.thaidelight.common.item.vegetations.papaya.PapayaFlowerItem;
import net.firemuffin303.thaidelight.util.registry.RegistryHolder;
import net.firemuffin303.thaidelight.util.registry.ResourceRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import vectorwing.farmersdelight.common.item.ConsumableItem;

import java.util.ArrayList;
import java.util.Map;
import java.util.function.Supplier;

import static net.firemuffin303.thaidelight.util.registry.ResourceRegistry.itemProps;

public class ModItems {
    public static final ResourceRegistry<CreativeModeTab> CREATIVE_TAB = ResourceRegistry.create(Registries.CREATIVE_MODE_TAB, ThaiDelight.MOD_ID);
    public static final ResourceRegistry<Item> ITEM = ResourceRegistry.create(Registries.ITEM, ThaiDelight.MOD_ID);

    public static final ArrayList<Supplier<Item>> FLAT_ITEMS = new ArrayList<>();


    public static final RegistryHolder<Item> MORTAR = register("mortar",() -> new BlockItem(ModBlocks.MORTAR.get(), itemProps().useBlockDescriptionPrefix()));

    //Blocks
    public static final RegistryHolder<Item> LIME_CRATE = register("lime_crate",() -> new BlockItem(ModBlocks.LIME_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PEPPER_CRATE = register("pepper_crate",() -> new BlockItem(ModBlocks.PEPPER_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> RAW_PAPAYA_CRATE = register("raw_papaya_crate",() -> new BlockItem(ModBlocks.RAW_PAPAYA_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PAPAYA_CRATE = register("papaya_crate",() -> new BlockItem(ModBlocks.PAPAYA_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> HOLY_BASIL_CRATE = register("holy_basil_crate",() -> new BlockItem(ModBlocks.HOLY_BASIL_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> BASIL_CRATE = register("basil_crate",() -> new BlockItem(ModBlocks.BASIL_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> BAMBOO_SHOOT_CRATE = register("bamboo_shoot_crate",() -> new BlockItem(ModBlocks.BAMBOO_SHOOT_CRATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> BUTTERFLY_PEA_CRATE = register("butterfly_pea_crate",() -> new BlockItem(ModBlocks.BUTTERFLY_PEA_CRATE.get(), itemProps().useBlockDescriptionPrefix()));

    //Crab
    public static final RegistryHolder<Item> CRAB_MEAT = registerFlatItem("flower_crab",() -> new Item(itemProps().food(ModFoods.CRAB.food(), ModFoods.CRAB.consumable())));
    public static final RegistryHolder<Item> COOKED_CRAB_MEAT = registerFlatItem("cooked_flower_crab",() -> new Item(itemProps().food(ModFoods.COOKED_CRAB.food(), ModFoods.COOKED_CRAB.consumable())));

    //Dragonfly
    public static final RegistryHolder<Item> DRAGONFLY = registerFlatItem("dragonfly",() -> new Item(itemProps().food(ModFoods.DRAGONFLY.food(), ModFoods.DRAGONFLY.consumable())));
    public static final RegistryHolder<Item> COOKED_DRAGONFLY = registerFlatItem("cooked_dragonfly",() -> new Item(itemProps().food(ModFoods.COOKED_DRAGONFLY.food(), ModFoods.COOKED_DRAGONFLY.consumable())));

    //Bucket
    public static final RegistryHolder<Item> FISH_SAUCE_BOTTLE = registerFlatItem("fish_sauce_bottle",() -> new ConsumableItem(drink(ModFoods.FISH_SAUCE),true,false)) ;
    public static final RegistryHolder<Item> FERMENTED_FISH = registerFlatItem("fermented_fish",() -> new ConsumableItem(bowlFood(ModFoods.FERMENTED_FISH), false, false));
    public static final RegistryHolder<Item> PAPAYA_JUICE = registerFlatItem("papaya_juice", PapayaJuiceItem::new);
    public static final RegistryHolder<Item> LIME_JUICE = registerFlatItem("lime_juice", LimeJuiceItem::new);
    public static final RegistryHolder<Item> HONEY_LIME_JUICE = registerFlatItem("honey_lime_juice", HoneyLimeJuiceItem::new);
    public static final RegistryHolder<Item> COCONUT_WATER = registerFlatItem("coconut_water", CoconutWaterJuiceItem::new);

    //Crops
    //------------- Lime ---------------
    public static final RegistryHolder<Item> LIME_SAPLING = register("lime_sapling",() -> new BlockItem(ModBlocks.LIME_SAPLING.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> LIME = registerFlatItem("lime",() -> new BlockItem(ModBlocks.LIME_BLOCK.get(), itemProps().food(ModFoods.LIME.food(), ModFoods.LIME.consumable())));
    public static final RegistryHolder<Item> SLICED_LIME = registerFlatItem("lime_slice",() -> new Item(itemProps().food(ModFoods.LIME_SLICE.food(), ModFoods.LIME_SLICE.consumable())));

    public static final RegistryHolder<Item> WILD_PEPPER_CROP = register("wild_pepper",() -> new BlockItem(ModBlocks.WILD_PEPPER_CROP.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PEPPER = registerFlatItem("pepper",() -> new Item(itemProps().food(ModFoods.PEPPER.food(), ModFoods.PEPPER.consumable())));
    public static final RegistryHolder<Item> PEPPER_SEED = registerFlatItem("pepper_seeds",() -> new BlockItem(ModBlocks.BUDDING_PEPPER_CROP.get(), itemProps()){
        @Override
        public void registerBlocks(Map<Block, Item> map, Item item) {
            super.registerBlocks(map, item);
            map.put(ModBlocks.PEPPER_CROP.get(),item);
        }
    });

    //------------------ Durian ------------------
    public static final RegistryHolder<Item> DURIAN_SAPLING = register("durian_sapling",() ->new BlockItem(ModBlocks.DURIAN_SAPLING.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_LEAVES = register("durian_leaves",() ->new BlockItem(ModBlocks.DURIAN_LEAVES.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_FLOWER = register("durian_flower",() ->new BlockItem(ModBlocks.DURIAN_FLOWER.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> SMALL_DURIAN = register("small_durian",() ->new BlockItem(ModBlocks.SMALL_DURIAN_BLOCK.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN = register("durian",() ->new BlockItem(ModBlocks.DURIAN_BLOCK.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_PULP = registerFlatItem("durian_pulp",() ->new Item(itemProps().food(ModFoods.DURIAN_PULP.food(), ModFoods.DURIAN_PULP.consumable())));
    //Durian Woodset item
    public static final RegistryHolder<Item> DURIAN_LOG = register("durian_log",() ->new BlockItem(ModBlocks.DURIAN_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_WOOD = register("durian_wood",() ->new BlockItem(ModBlocks.DURIAN_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_DURIAN_LOG = register("stripped_durian_log",() ->new BlockItem(ModBlocks.STRIPPED_DURIAN_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_DURIAN_WOOD = register("stripped_durian_wood",() ->new BlockItem(ModBlocks.STRIPPED_DURIAN_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_PLANKS = register("durian_planks",() ->new BlockItem(ModBlocks.DURIAN_PLANKS.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_STAIRS = register("durian_stairs",() ->new BlockItem(ModBlocks.DURIAN_STAIRS.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_SLAB = register("durian_slab",() ->new BlockItem(ModBlocks.DURIAN_SLAB.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_FENCE = register("durian_fence",() ->new BlockItem(ModBlocks.DURIAN_FENCE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_FENCE_GATE = register("durian_fence_gate",() ->new BlockItem(ModBlocks.DURIAN_FENCE_GATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_DOOR = register("durian_door",() ->new BlockItem(ModBlocks.DURIAN_DOOR.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_TRAPDOOR = register("durian_trapdoor",() ->new BlockItem(ModBlocks.DURIAN_TRAPDOOR.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_PRESSURE_PLATE = register("durian_pressure_plate",() ->new BlockItem(ModBlocks.DURIAN_PRESSURE_PLATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_BUTTON = register("durian_button",() ->new BlockItem(ModBlocks.DURIAN_BUTTON.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_SIGN = register("durian_sign",() ->new StandingAndWallBlockItem(ModBlocks.DURIAN_SIGN.get(), ModBlocks.DURIAN_WALL_SIGN.get(), Direction.DOWN, itemProps().stacksTo(16).signText().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_HANGING_SIGN = register("durian_hanging_sign",() ->new HangingSignItem(ModBlocks.DURIAN_HANGING_SIGN.get(), ModBlocks.DURIAN_WALL_HANGING_SIGN.get(), itemProps().stacksTo(16).signText().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_CABINET = register("durian_cabinet",() ->new BlockItem(ModBlocks.DURIAN_CABINET.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> DURIAN_BOAT = register("durian_boat",() -> new BoatItem(itemProps().stacksTo(1).spawns(ModEntityTypes.DURIAN_BOAT)));
    public static final RegistryHolder<Item> DURIAN_CHEST_BOAT = register("durian_chest_boat",() -> new BoatItem(itemProps().stacksTo(1).spawns(ModEntityTypes.DURIAN_CHEST_BOAT)));

    public static final RegistryHolder<Item> DURIAN_PEEL = registerFlatItem("durian_peel",() ->new Item(itemProps()));
    public static final RegistryHolder<Item> DURIAN_PEEL_BLOCK = register("durian_peel_block",() ->new BlockItem(ModBlocks.DURIAN_PEEL_BLOCK.get(), itemProps().useBlockDescriptionPrefix()));
    //------------------ 🥥 COCONUT 🥥 ------------------
    public static final RegistryHolder<Item> COCONUT_SAPLING = register("coconut_sapling",() ->new BlockItem(ModBlocks.COCONUT_SAPLING.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_LEAF = register("coconut_leaf",() ->new BlockItem(ModBlocks.COCONUT_LEAF.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> BUDDING_COCONUT_LEAF = register("budding_coconut_leaf",() ->new BlockItem(ModBlocks.BUDDING_COCONUT_LEAF.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_LEAF_BLOCK = register("coconut_leaf_block",() ->new BlockItem(ModBlocks.COCONUT_LEAF_BLOCK.get(), itemProps().useBlockDescriptionPrefix()));
    //COCONUT Woodset item
    public static final RegistryHolder<Item> COCONUT_LOG = register("coconut_log",() ->new BlockItem(ModBlocks.COCONUT_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_WOOD = register("coconut_wood",() ->new BlockItem(ModBlocks.COCONUT_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_COCONUT_LOG = register("stripped_coconut_log",() ->new BlockItem(ModBlocks.STRIPPED_COCONUT_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_COCONUT_WOOD = register("stripped_coconut_wood",() ->new BlockItem(ModBlocks.STRIPPED_COCONUT_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_PLANKS = register("coconut_planks",() ->new BlockItem(ModBlocks.COCONUT_PLANKS.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_STAIRS = register("coconut_stairs",() ->new BlockItem(ModBlocks.COCONUT_STAIRS.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_SLAB = register("coconut_slab",() ->new BlockItem(ModBlocks.COCONUT_SLAB.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_FENCE = register("coconut_fence",() ->new BlockItem(ModBlocks.COCONUT_FENCE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_FENCE_GATE = register("coconut_fence_gate",() ->new BlockItem(ModBlocks.COCONUT_FENCE_GATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_DOOR = register("coconut_door",() ->new BlockItem(ModBlocks.COCONUT_DOOR.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_TRAPDOOR = register("coconut_trapdoor",() ->new BlockItem(ModBlocks.COCONUT_TRAPDOOR.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_PRESSURE_PLATE = register("coconut_pressure_plate",() ->new BlockItem(ModBlocks.COCONUT_PRESSURE_PLATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_BUTTON = register("coconut_button",() ->new BlockItem(ModBlocks.COCONUT_BUTTON.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_SIGN = register("coconut_sign",() ->new StandingAndWallBlockItem(ModBlocks.COCONUT_SIGN.get(), ModBlocks.COCONUT_WALL_SIGN.get(), Direction.DOWN, itemProps().stacksTo(16).signText().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_HANGING_SIGN = register("coconut_hanging_sign",() ->new HangingSignItem(ModBlocks.COCONUT_HANGING_SIGN.get(), ModBlocks.COCONUT_WALL_HANGING_SIGN.get(), itemProps().stacksTo(16).signText().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_CABINET = register("coconut_cabinet",() ->new BlockItem(ModBlocks.COCONUT_CABINET.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_BOAT = register("coconut_boat",() -> new BoatItem(itemProps().stacksTo(1).spawns(ModEntityTypes.COCONUT_BOAT)));
    public static final RegistryHolder<Item> COCONUT_CHEST_BOAT = register("coconut_chest_boat",() -> new BoatItem(itemProps().stacksTo(1).spawns(ModEntityTypes.COCONUT_CHEST_BOAT)));

    public static final RegistryHolder<Item> COCONUT = register("coconut",() ->new CoconutItem(itemProps()));
    public static final RegistryHolder<Item> STRIPPED_COCONUT = register("stripped_coconut",() ->new BlockItem(ModBlocks.STRIPPED_COCONUT.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_LEAF_MAT = register("coconut_leaf_mat",() ->new BlockItem(ModBlocks.COCONUT_LEAF_CARPET.get(), itemProps().useBlockDescriptionPrefix()));


    //------------------ 🥭 MANGO 🥭 --------------------
    public static final RegistryHolder<Item> MANGO_SAPLING = register("mango_sapling",() ->new BlockItem(ModBlocks.MANGO_SAPLING.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_LEAVES = register("mango_leaves",() ->new BlockItem(ModBlocks.MANGO_LEAVES.get(), itemProps().useBlockDescriptionPrefix()));

    public static final RegistryHolder<Item> MANGO_LOG = register("mango_log",() ->new BlockItem(ModBlocks.MANGO_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_WOOD = register("mango_wood",() ->new BlockItem(ModBlocks.MANGO_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_MANGO_LOG = register("stripped_mango_log",() ->new BlockItem(ModBlocks.STRIPPED_MANGO_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_MANGO_WOOD = register("stripped_mango_wood",() ->new BlockItem(ModBlocks.STRIPPED_MANGO_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_PLANKS = register("mango_planks",() ->new BlockItem(ModBlocks.MANGO_PLANKS.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_STAIRS = register("mango_stairs",() ->new BlockItem(ModBlocks.MANGO_STAIRS.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_SLAB = register("mango_slab",() ->new BlockItem(ModBlocks.MANGO_SLAB.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_FENCE = register("mango_fence",() ->new BlockItem(ModBlocks.MANGO_FENCE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_FENCE_GATE = register("mango_fence_gate",() ->new BlockItem(ModBlocks.MANGO_FENCE_GATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_DOOR = register("mango_door",() ->new BlockItem(ModBlocks.MANGO_DOOR.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_TRAPDOOR = register("mango_trapdoor",() ->new BlockItem(ModBlocks.MANGO_TRAPDOOR.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_PRESSURE_PLATE = register("mango_pressure_plate",() ->new BlockItem(ModBlocks.MANGO_PRESSURE_PLATE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_BUTTON = register("mango_button",() ->new BlockItem(ModBlocks.MANGO_BUTTON.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_SIGN = register("mango_sign",() ->new StandingAndWallBlockItem(ModBlocks.MANGO_SIGN.get(), ModBlocks.MANGO_WALL_SIGN.get(), Direction.DOWN, itemProps().stacksTo(16).signText().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_HANGING_SIGN = register("mango_hanging_sign",() ->new HangingSignItem(ModBlocks.MANGO_HANGING_SIGN.get(), ModBlocks.MANGO_WALL_HANGING_SIGN.get(), itemProps().stacksTo(16).signText().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_CABINET = register("mango_cabinet",() ->new BlockItem(ModBlocks.MANGO_CABINET.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_BOAT = register("mango_boat",() -> new BoatItem(itemProps().stacksTo(1).spawns(ModEntityTypes.MANGO_BOAT)));
    public static final RegistryHolder<Item> MANGO_CHEST_BOAT = register("mango_chest_boat",() -> new BoatItem(itemProps().stacksTo(1).spawns(ModEntityTypes.MANGO_CHEST_BOAT)));

    public static final RegistryHolder<Item> MANGO_SLICE = registerFlatItem("mango_slice",() ->new Item(itemProps().food(ModFoods.MANGO_SLICE.food(), ModFoods.MANGO_SLICE.consumable())));

    //----- 🍐 Papaya 🍐 -----------------------------------
    public static final RegistryHolder<Item> PAPAYA = registerFlatItem("papaya",() ->new BlockItem(ModBlocks.STACKABLE_PAPAYA.get(), itemProps().food(ModFoods.PAPAYA.food(), ModFoods.PAPAYA.consumable())));
    public static final RegistryHolder<Item> PAPAYA_FLOWER = register("papaya_flower",() ->new PapayaFlowerItem(itemProps()));
    public static final RegistryHolder<Item> SLICED_PAPAYA = registerFlatItem("papaya_slice",() ->new Item(itemProps().food(ModFoods.SLICED_PAPAYA.food(), ModFoods.SLICED_PAPAYA.consumable())));
    public static final RegistryHolder<Item> RAW_PAPAYA = registerFlatItem("raw_papaya",() ->new BlockItem(ModBlocks.STACKABLE_RAW_PAPAYA.get(), itemProps().food(ModFoods.RAW_PAPAYA.food(), ModFoods.RAW_PAPAYA.consumable())));
    public static final RegistryHolder<Item> GREEN_MANGO = registerFlatItem("green_mango",() ->new Item(itemProps().food(ModFoods.RAW_PAPAYA.food(), ModFoods.RAW_PAPAYA.consumable())
            .component(net.minecraft.core.component.DataComponents.LORE, new net.minecraft.world.item.component.ItemLore(java.util.List.of(
                    net.minecraft.network.chat.Component.translatable("tooltip.muffins_thaidelight.green_mango").withStyle(style -> style.withItalic(false).withColor(net.minecraft.ChatFormatting.GRAY)))))));
    public static final RegistryHolder<Item> RAW_PAPAYA_SLICE = registerFlatItem("raw_papaya_slice",() ->new Item(itemProps().food(ModFoods.SLICED_UNRIPE_PAPAYA.food(), ModFoods.SLICED_UNRIPE_PAPAYA.consumable())));
    public static final RegistryHolder<Item> PAPAYA_LOG = register("papaya_log",() ->new BlockItem(ModBlocks.PAPAYA_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_PAPAYA_LOG = register("stripped_papaya_log",() ->new BlockItem(ModBlocks.STRIPPED_PAPAYA_LOG.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PAPAYA_WOOD = register("papaya_wood",() ->new BlockItem(ModBlocks.PAPAYA_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> STRIPPED_PAPAYA_WOOD = register("stripped_papaya_wood",() ->new BlockItem(ModBlocks.STRIPPED_PAPAYA_WOOD.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PAPAYA_LEAVES = register("papaya_leaves",() ->new BlockItem(ModBlocks.PAPAYA_LEAVES.get(), itemProps().useBlockDescriptionPrefix()));

    public static final RegistryHolder<Item> PAPAYA_SAPLING = register("papaya_sapling",() ->new BlockItem(ModBlocks.PAPAYA_SAPLING.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PAPAYA_SEEDS = registerFlatItem("papaya_seeds",() ->new BlockItem(ModBlocks.PAPAYA_CROP.get(), itemProps()){
        @Override
        public void registerBlocks(Map<Block, Item> map, Item item) {
            super.registerBlocks(map, item);
            map.put(ModBlocks.PAPAYA_CROP.get(),item);
        }
    });


    public static final RegistryHolder<Item> BASIL = registerFlatItem("basil",() ->new BlockItem(ModBlocks.BASIL.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> WILD_BASIL = register("wild_basil",() ->new BlockItem(ModBlocks.WILD_BASIL.get(), itemProps().useBlockDescriptionPrefix()));

    public static final RegistryHolder<Item> BAMBOO_SHOOT = registerFlatItem("bamboo_shoot",() ->new BlockItem(Blocks.BAMBOO_SAPLING, itemProps()));

    //--- 🍔 Food 🍔---
    public static final RegistryHolder<Item> SOMTAM_FEAST = registerFlatItem("somtam_feast",() ->new BlockItem(ModBlocks.SOMTAM_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> SOMTAM = registerFlatItem("somtam",() -> new ConsumableItem(bowlFood(ModFoods.SOMTAM), false, false));

    public static final RegistryHolder<Item> LARB_FEAST = registerFlatItem("larb_feast",() ->new BlockItem(ModBlocks.LARB_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> LARB = registerFlatItem("larb",() -> new ConsumableItem(bowlFood(ModFoods.LARB), false, false));

    public static final RegistryHolder<Item> CRAB_FRIED_RICE_FEAST = registerFlatItem("crab_fried_rice_feast",() ->new BlockItem(ModBlocks.CRAB_FRIED_RICE_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> CRAB_FRIED_RICE = registerFlatItem("crab_fried_rice",() -> new ConsumableItem(bowlFood(ModFoods.CRAB_FRIED_RICE), false, false));

    public static final RegistryHolder<Item> STIR_FRIED_NOODLE = registerFlatItem("stir_fried_noodle",() -> new ConsumableItem(bowlFood(ModFoods.STIR_FRIED_NOODLE), false, false));

    public static final RegistryHolder<Item> FRIED_DURIAN = registerFlatItem("fried_durian",() ->new Item(itemProps().food(ModFoods.FRIED_DURIAN.food(), ModFoods.FRIED_DURIAN.consumable())));

    public static final RegistryHolder<Item> COCONUT_MILK_BOTTLE = registerFlatItem("coconut_milk_bottle",() ->new Item(drink(null)));
    public static final RegistryHolder<Item> COCONUT_SLICE = registerFlatItem("coconut_slice",() -> new ConsumableItem(itemProps().food(ModFoods.COCONUT_MEAT.food(), ModFoods.COCONUT_MEAT.consumable()).craftRemainder(Items.BOWL), false, false));

    public static final RegistryHolder<Item> PHAT_KAPHRAO_FEAST = registerFlatItem("phat_kaphrao_feast",() ->new BlockItem(ModBlocks.PHAT_KAPHRAO_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PHAT_KAPHRAO = registerFlatItem("phat_kaphrao",() -> new ConsumableItem(bowlFood(ModFoods.PHAT_KAPHRAO), false, false));

    public static final RegistryHolder<Item> PINEAPPLE_FRIED_RICE_FEAST = registerFlatItem("pineapple_fried_rice_feast",() -> new BlockItem(ModBlocks.PINEAPPLE_FRIED_RICE_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> PINEAPPLE_FRIED_RICE = registerFlatItem("pineapple_fried_rice",() -> new Item(bowlFood(ModFoods.PINEAPPLE_FRIED_RICE)));

    public static final RegistryHolder<Item> DURIAN_CURRY = registerFlatItem("durian_curry",() -> new ConsumableItem(bowlFood(ModFoods.DURIAN_CURRY), false, false));
    public static final RegistryHolder<Item> DURIAN_CAKE = registerFlatItem("durian_cake",() -> new BlockItem(ModBlocks.DURIAN_CAKE.get(), itemProps().useBlockDescriptionPrefix().stacksTo(1)));
    public static final RegistryHolder<Item> DURIAN_CAKE_SLICE = registerFlatItem("durian_cake_slice",() -> new Item(itemProps().food(ModFoods.DURIAN_CAKE.food(), ModFoods.DURIAN_CAKE.consumable())));
    public static final RegistryHolder<Item> DURIAN_SLICE_FEAST = registerFlatItem("durian_slice_feast",() -> new BlockItem(ModBlocks.DURIAN_SLICE_FEAST.get(), itemProps().useBlockDescriptionPrefix() ));


    public static final RegistryHolder<Item> MANGO_STICKY_RICE_FEAST = registerFlatItem("mango_sticky_rice_feast",() -> new BlockItem(ModBlocks.MANGO_STICKY_RICE_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_STICKY_RICE = registerFlatItem("mango_sticky_rice",() -> new ConsumableItem(bowlFood(ModFoods.MANGO_STICKY_RICE), false, false));
    public static final RegistryHolder<Item> MANGO_CHEESECAKE = registerFlatItem("mango_cheesecake",() -> new BlockItem(ModBlocks.MANGO_CHEESECAKE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> MANGO_CHEESECAKE_SLICE = registerFlatItem("mango_cheesecake_slice",() -> new Item(itemProps().food(ModFoods.MANGO_PIE.food(), ModFoods.MANGO_PIE.consumable())));

    public static final RegistryHolder<Item> COCONUT_JELLY = registerFlatItem("coconut_jelly",() -> new Item(itemProps().food(ModFoods.COCONUT_JELLO.food(), ModFoods.COCONUT_JELLO.consumable())));
    public static final RegistryHolder<Item> KHANOM_BABIN = registerFlatItem("khanom_babin",() -> new Item(itemProps().food(ModFoods.KHANOM_BABIN.food(), ModFoods.KHANOM_BABIN.consumable())));
    public static final RegistryHolder<Item> COCONUT_PIE = registerFlatItem("coconut_pie",() -> new BlockItem(ModBlocks.COCONUT_PIE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> COCONUT_PIE_SLICE = registerFlatItem("coconut_pie_slice",() -> new Item(itemProps().food(ModFoods.COCONUT_PIE_SLICE.food(), ModFoods.COCONUT_PIE_SLICE.consumable())));
    public static final RegistryHolder<Item> HONEY_COCONUT_PIE = registerFlatItem("honey_coconut_pie",() -> new BlockItem(ModBlocks.HONEY_COCONUT_PIE.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> HONEY_COCONUT_PIE_SLICE = registerFlatItem("honey_coconut_pie_slice",() -> new Item(itemProps().food(ModFoods.COCONUT_PIE_SLICE.food(), ModFoods.COCONUT_PIE_SLICE.consumable())){
        @Override
        public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity) {
            if (!level.isClientSide()) {
                livingEntity.removeEffect(MobEffects.POISON);
            }
            return super.finishUsingItem(itemStack, level, livingEntity);
        }
    });

    public static final RegistryHolder<Item> OMELETTE_FEAST = registerFlatItem("omelette_feast",() -> new BlockItem(ModBlocks.OMELETTE_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> OMELETTE = registerFlatItem("omelette",() -> new Item(bowlFood(ModFoods.OMELETTE)));
    public static final RegistryHolder<Item> BASIL_OMELETTE_FEAST = registerFlatItem("basil_omelette_feast",() -> new BlockItem(ModBlocks.BASIL_OMELETTE_FEAST.get(), itemProps().useBlockDescriptionPrefix()));
    public static final RegistryHolder<Item> BASIL_OMELETTE = registerFlatItem("basil_omelette",() -> new Item(bowlFood(ModFoods.BASIL_OMELETTE)));

    public static final RegistryHolder<Item> BAMBOO_SHOOT_SOUP = registerFlatItem("bamboo_shoot_soup",() -> new Item(bowlFood(ModFoods.BAMBOO_SOUP)));
    public static final RegistryHolder<Item> STEAMED_BAMBOO_SHOOT = registerFlatItem("steamed_bamboo_shoot", () ->new Item(bowlFood(ModFoods.STEAMED_BAMBOO_SHOOT)));

    public static final RegistryHolder<Item> BUTTERFLY_PEA = registerFlatItem("butterfly_pea",() -> new BlockItem(ModBlocks.BUTTERFLY_PEA_WALL.get(), itemProps()));
    //I KNOW IT'S NOT THAI. BUT THERE IS MORTAR AND BASIL IN THE SAME MOD. HOW COULD I MISS THIS OPPORTUNITY.
    public static final RegistryHolder<Item> PESTO_SAUCE = registerFlatItem("pesto_sauce",() -> new ConsumableItem(itemProps().food(ModFoods.PESTO_SAUCE.food(), ModFoods.PESTO_SAUCE.consumable()).craftRemainder(Items.BOWL), false, false));


    public static final RegistryHolder<Item> BUTTERFLY_PEA_SEEDS = registerFlatItem("butterfly_pea_seeds", () ->new BlockItem(ModBlocks.BUDDING_BUTTERFLY_PEA_BLOCK.get(), itemProps()));
    public static final RegistryHolder<Item> BUTTERFLY_PEA_TEA = registerFlatItem("butterfly_pea_tea", ButterflyPeaJuiceItem::new);

    public static final RegistryHolder<Item> KHANOM_CHAN = registerFlatItem("khanom_chan",() -> new DyeableItem(itemProps().food(ModFoods.KHANOM_CHAN.food(), ModFoods.KHANOM_CHAN.consumable())));
    public static final RegistryHolder<Item> COCONUT_MILK_ICE_CREAM = register("coconut_milk_ice_cream",() -> new Item(bowlFood(ModFoods.COCONUT_MILK_ICE_CREAM)));

    public static final RegistryHolder<Item> BANANA_IN_COCONUT_MILK = registerFlatItem("banana_in_coconut_milk",() -> new Item(bowlFood(ModFoods.BANANA_IN_COCONUT_MILK)));



    public static final Supplier<CreativeModeTab> MOD_TAB = CREATIVE_TAB.register("main", () -> FabricCreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + ThaiDelight.MOD_ID + ".main"))
            .icon(() -> new ItemStack(ModBlocks.MORTAR.get()))
            .displayItems(RegistryUtils::itemsGenerator)
            .build());

    public static RegistryHolder<Item> registerFlatItem(String id, Supplier<Item> item) {
        RegistryHolder<Item> registeredItem = register(id, item);
        FLAT_ITEMS.add(registeredItem);
        return registeredItem;
    }

    public static RegistryHolder<Item> register(String id, Supplier<Item> item) {
        return ITEM.register(id, item);
    }

    public static void init() {
    }

    // ===== Thay cho các hàm @ExpectPlatform: thuộc tính món ăn kiểu Farmer's Delight 26.3 =====

    public static Item.Properties food(ModFoods.Food food) {
        return itemProps().food(food.food(), food.consumable());
    }

    public static Item.Properties bowlFood(ModFoods.Food food) {
        return food(food).craftRemainder(Items.BOWL).stacksTo(16);
    }

    /** Đồ uống đựng trong chai thủy tinh; {@code food} null là đồ uống không có giá trị dinh dưỡng. */
    public static Item.Properties drink(ModFoods.Food food) {
        Item.Properties properties = itemProps().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16);
        if (food == null) {
            return properties.component(DataComponents.CONSUMABLE, net.minecraft.world.item.component.Consumables.DEFAULT_DRINK);
        }
        return properties.food(food.food(), food.consumable());
    }

    /** Xoài dùng chung: quả Xoài của Fruits Delight (Thai's giữ cây, lá và quả treo; Fruits Delight giữ quả). */
    public static Item mango() {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.getValue(
                net.minecraft.resources.Identifier.fromNamespaceAndPath("fruitsdelight", "mango"));
    }
}
