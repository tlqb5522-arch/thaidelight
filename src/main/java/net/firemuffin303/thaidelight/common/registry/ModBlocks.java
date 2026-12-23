package net.firemuffin303.thaidelight.common.registry;

import net.minecraft.world.entity.EntityTypes;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.block.cauldron.CoconutCauldron;
import net.firemuffin303.thaidelight.common.block.cauldron.CoconutMilkCauldron;
import net.firemuffin303.thaidelight.common.block.cauldron.FermentedFishCauldronBlock;
import net.firemuffin303.thaidelight.common.block.feast.*;
import net.firemuffin303.thaidelight.common.block.stations.MortarBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.basil.BasilCropBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.butterfly_pea.BuddingButterflyPeaBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.butterfly_pea.ButterflyPeaVineBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.butterfly_pea.WallFlowerBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.coconut.*;
import net.firemuffin303.thaidelight.common.block.vegetations.durian.*;
import net.firemuffin303.thaidelight.common.block.vegetations.lime.LimeBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.lime.LimePlantBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.lime.LimeSaplingBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.mango.HangingMangoBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.mango.MangoLeavesBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.mango.StackableMangoBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.papaya.*;
import net.firemuffin303.thaidelight.common.block.vegetations.pepper.BuddingPepperBlock;
import net.firemuffin303.thaidelight.common.block.vegetations.pepper.PepperCropBlock;
import net.firemuffin303.thaidelight.util.registry.RegistryHolder;
import net.firemuffin303.thaidelight.util.registry.ResourceRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.block.WildCropBlock;

import java.util.ArrayList;
import java.util.function.Supplier;

import static net.firemuffin303.thaidelight.util.registry.ResourceRegistry.blockProps;
import static net.firemuffin303.thaidelight.util.registry.ResourceRegistry.copy;
import static net.firemuffin303.thaidelight.util.registry.ResourceRegistry.dropLike;
import static net.minecraft.world.level.block.Blocks.*;

public class ModBlocks {
    public static final ResourceRegistry<Block> BLOCK = ResourceRegistry.create(Registries.BLOCK,ThaiDelight.MOD_ID);

    public static final ArrayList<RegistryHolder<Block>> CRATES = new ArrayList<>();
    public static final ArrayList<RegistryHolder<Block>> CABINET = new ArrayList<>();

    //Functional Block
    public static final RegistryHolder<Block> MORTAR = register("mortar",() -> new MortarBlock(blockProps().mapColor(MapColor.TERRACOTTA_RED).strength(0.5f,6.0f).noOcclusion().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.DECORATED_POT)));

    //Crate
    public static final RegistryHolder<Block> LIME_CRATE = registerCrate("lime_crate");
    public static final RegistryHolder<Block> PEPPER_CRATE = registerCrate("pepper_crate");
    public static final RegistryHolder<Block> RAW_PAPAYA_CRATE = registerCrate("raw_papaya_crate");
    public static final RegistryHolder<Block> PAPAYA_CRATE = registerCrate("papaya_crate");
    public static final RegistryHolder<Block> HOLY_BASIL_CRATE = registerCrate("holy_basil_crate");
    public static final RegistryHolder<Block> BASIL_CRATE = registerCrate("basil_crate");
    public static final RegistryHolder<Block> BAMBOO_SHOOT_CRATE = registerCrate("bamboo_shoot_crate");
    public static final RegistryHolder<Block> BUTTERFLY_PEA_CRATE = registerCrate("butterfly_pea_crate");


    //Wild Crops
    public static final RegistryHolder<Block> WILD_PEPPER_CROP = register("wild_pepper", () -> new WildCropBlock(MobEffects.NAUSEA, 6, copy(Blocks.TALL_GRASS)));
    public static final RegistryHolder<Block> WILD_BASIL = register("wild_basil",() -> new WildCropBlock(MobEffects.HUNGER, 6, copy(Blocks.TALL_GRASS)));
    public static final RegistryHolder<Block> POTTED_BASIL = register("potted_basil",() -> flowerPot(ModBlocks.WILD_BASIL.get()));

    //# Crops
    //## Lime
    public static final RegistryHolder<Block> LIME_PLANT = register("lime_plant",() -> new LimePlantBlock(blockProps().mapColor(MapColor.PLANT).randomTicks().noCollision().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.AZALEA_LEAVES).ignitedByLava().pushReaction(PushReaction.POPPED)));

    public static final RegistryHolder<Block> LIME_SAPLING = register("lime_sapling",() -> new LimeSaplingBlock(copy(OAK_SAPLING)));
    public static final RegistryHolder<Block> POTTED_LIME_SAPLING = register("potted_lime_sapling",() ->  flowerPot(ModBlocks.LIME_SAPLING.get()));
    public static final RegistryHolder<Block> LIME_BLOCK = register("lime_block",() -> new LimeBlock(blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)));

    public static final RegistryHolder<Block> PEPPER_CROP = register("pepper_crop",() -> new PepperCropBlock(copy(Blocks.POTATOES)));
    public static final RegistryHolder<Block> BUDDING_PEPPER_CROP = register("budding_pepper_crop",createBuddingPepperBlock(() -> copy(POTATOES)));

    //Durian
    public static final RegistryHolder<Block> DURIAN_SAPLING = register("durian_sapling",() ->  new SaplingBlock(ModFeatures.DURIAN, blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.GRASS).pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> POTTED_DURIAN_SAPLING = register("potted_durian_sapling",() -> flowerPot(DURIAN_SAPLING.get()));
    public static final RegistryHolder<Block> DURIAN_FLOWER = register("durian_flower",() -> new DurianFlowerBlock(blockProps().mapColor(MapColor.PLANT).instabreak().noCollision().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.SPORE_BLOSSOM).pushReaction(PushReaction.POPPED).randomTicks()));

    public static final RegistryHolder<Block> HANGING_DURIAN = register("hanging_durian",() -> new HangingDurianBlock(blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).pushReaction(PushReaction.POPPED).randomTicks()));

    public static final RegistryHolder<Block> SMALL_DURIAN_BLOCK = register("small_durian",() -> new SmallDurianBlock(
            blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> DURIAN_BLOCK = register("durian",() -> new DurianBlock(blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> DURIAN_LEAVES = register("durian_leaves",() -> new DurianLeaveBlock(copy(Blocks.OAK_LEAVES)));

    //Durian Woodset
    public static final RegistryHolder<Block> DURIAN_LOG = register("durian_log",() ->  log(MapColor.COLOR_LIGHT_GREEN, MapColor.COLOR_RED));
    public static final RegistryHolder<Block> DURIAN_WOOD = register("durian_wood",() -> new RotatedPillarBlock(blockProps().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> STRIPPED_DURIAN_LOG = register("stripped_durian_log", () ->  log(MapColor.COLOR_RED,MapColor.COLOR_RED));
    public static final RegistryHolder<Block> STRIPPED_DURIAN_WOOD = register("stripped_durian_wood",() -> new RotatedPillarBlock(blockProps().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> DURIAN_PLANKS = register("durian_planks",() -> new Block(blockProps()
            .mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0f,3.0f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> DURIAN_STAIRS = register("durian_stairs",() ->  new StairBlock(DURIAN_PLANKS.get().defaultBlockState(), copy(DURIAN_PLANKS.get())));
    public static final RegistryHolder<Block> DURIAN_SLAB = register("durian_slab",() -> new SlabBlock(copy(DURIAN_PLANKS.get())));
    public static final RegistryHolder<Block> DURIAN_FENCE = register("durian_fence", () -> new FenceBlock(copy(DURIAN_PLANKS.get())));
    public static final RegistryHolder<Block> DURIAN_FENCE_GATE = register("durian_fence_gate",() -> new FenceGateBlock(
            ModBlockSetTypes.DURIAN_WOOD_TYPE,
            blockProps()
            .mapColor(DURIAN_PLANKS.get().defaultMapColor())
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0f,3.0f)
            .ignitedByLava()));
    public static final RegistryHolder<Block> DURIAN_DOOR = register("durian_door",() -> new DoorBlock(
            ModBlockSetTypes.DURIAN_BLOCK_SET,
            blockProps()
            .mapColor(DURIAN_PLANKS.get().defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0f)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
    ));
    public static final RegistryHolder<Block> DURIAN_TRAPDOOR = register("durian_trapdoor",() -> new TrapDoorBlock(
            ModBlockSetTypes.DURIAN_BLOCK_SET,
            blockProps()
            .mapColor(DURIAN_PLANKS.get().defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0f)
            .noOcclusion()
            .isValidSpawn((a,b,c,d) -> false)
            .ignitedByLava()
    ));

    public static final RegistryHolder<Block> DURIAN_PRESSURE_PLATE = register("durian_pressure_plate",() -> new PressurePlateBlock(
            ModBlockSetTypes.DURIAN_BLOCK_SET,
            blockProps()
                    .mapColor(DURIAN_PLANKS.get().defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(0.5f)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
    ));

    public static final RegistryHolder<Block> DURIAN_BUTTON = register("durian_button",() -> woodenButton(ModBlockSetTypes.DURIAN_BLOCK_SET));
    public static final RegistryHolder<Block> DURIAN_SIGN = register("durian_sign", () -> new StandingSignBlock(ModBlockSetTypes.DURIAN_WOOD_TYPE, blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .strength(1.0f)
                    .ignitedByLava()));

    public static final RegistryHolder<Block> DURIAN_WALL_SIGN = register("durian_wall_sign",() -> new WallSignBlock(ModBlockSetTypes.DURIAN_WOOD_TYPE, dropLike(ModBlocks.DURIAN_SIGN)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .strength(1.0f)
                    .ignitedByLava()));

    public static final RegistryHolder<Block> DURIAN_HANGING_SIGN = register("durian_hanging_sign",() -> new CeilingHangingSignBlock(ModBlockSetTypes.DURIAN_WOOD_TYPE, blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .strength(1.0f)
                    .ignitedByLava()));

    public static final RegistryHolder<Block> DURIAN_WALL_HANGING_SIGN = register("durian_wall_hanging_sign",() -> new WallHangingSignBlock(ModBlockSetTypes.DURIAN_WOOD_TYPE, dropLike(ModBlocks.DURIAN_HANGING_SIGN).mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .strength(1.0f)
                    .ignitedByLava()));

    public static final RegistryHolder<Block> DURIAN_CABINET = registerCabinet("durian_cabinet");
    public static final RegistryHolder<Block> DURIAN_PEEL_BLOCK = register("durian_peel_block",() ->new Block(blockProps()
            .mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0f,3.0f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));


    //----------------------Coconut
    public static final RegistryHolder<Block> COCONUT = register("coconut",() ->new CoconutBlock(blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> STRIPPED_COCONUT = register("stripped_coconut",() ->new CoconutBlock(blockProps().mapColor(MapColor.COLOR_BROWN).strength(1.0f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> COCONUT_SAPLING_CROP = register("coconut_sapling_crop",() ->new CoconutSaplingCropBlock(blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.CROP).pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> COCONUT_SAPLING = register("coconut_sapling",() ->new CoconutSaplingBlock(copy(OAK_SAPLING)){
        @Override
        public boolean mayPlaceOn(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
            return super.mayPlaceOn(blockState, blockGetter, blockPos) || blockState.is(BlockTags.SAND);
        }
    });
    public static final RegistryHolder<Block> POTTED_COCONUT_SAPLING = register("potted_coconut_sapling",() ->flowerPot(COCONUT_SAPLING.get()));
    public static final RegistryHolder<Block> COCONUT_LEAF = register("coconut_leaf",() ->new CoconutLeafBlock(blockProps()
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.GRASS)
            .noOcclusion()
            .isValidSpawn(ModBlocks::ocelotOrParrot)
            .isSuffocating((b,a,c) -> false)
            .isViewBlocking((b,a,c,d) -> false)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor((b,a,c) -> false)));
    public static final RegistryHolder<Block> COCONUT_LEAF_END = register("coconut_leaf_end",() ->new CoconutLeafEndBlock(dropLike(ModBlocks.COCONUT_LEAF)
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.GRASS)
            .noOcclusion()
            .isValidSpawn(ModBlocks::ocelotOrParrot)
            .isSuffocating((b,a,c) -> false)
            .isViewBlocking((b,a,c,d) -> false)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor((b,a,c) -> false)));
    public static final RegistryHolder<Block> BUDDING_COCONUT_LEAF = register("budding_coconut_leaf",() ->new BuddingCoconutLeafBlock(blockProps()
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.GRASS)
            .noOcclusion()
            .isValidSpawn(ModBlocks::ocelotOrParrot)
            .isSuffocating((b,a,c) -> false)
            .isViewBlocking((b,a,c,d) -> false)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor((b,a,c) -> false)
            .randomTicks()));

    public static final RegistryHolder<Block> COCONUT_LEAF_BLOCK = register("coconut_leaf_block",() ->new BundledCoconutLeafBlock(blockProps().mapColor(MapColor.COLOR_GREEN).strength(0.5F, 2.5F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.GRASS)));

    public static final RegistryHolder<Block> COCONUT_LOG = register("coconut_log",() -> log(MapColor.COLOR_BROWN,MapColor.COLOR_YELLOW));
    public static final RegistryHolder<Block> COCONUT_WOOD = register("coconut_wood",() ->new RotatedPillarBlock(blockProps()
            .mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> STRIPPED_COCONUT_LOG = register("stripped_coconut_log", () ->log(MapColor.COLOR_RED,MapColor.COLOR_RED));
    public static final RegistryHolder<Block> STRIPPED_COCONUT_WOOD = register("stripped_coconut_wood",() ->new RotatedPillarBlock(blockProps()
            .mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> COCONUT_PLANKS = register("coconut_planks",() ->new Block(blockProps()
            .mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0f,3.0f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> COCONUT_STAIRS = register("coconut_stairs",() ->new StairBlock(COCONUT_PLANKS.get().defaultBlockState(),copy(COCONUT_PLANKS.get())));
    public static final RegistryHolder<Block> COCONUT_SLAB = register("coconut_slab",() ->new SlabBlock(copy(COCONUT_PLANKS.get())));
    public static final RegistryHolder<Block> COCONUT_FENCE = register("coconut_fence",() ->new FenceBlock(copy(COCONUT_PLANKS.get())));
    public static final RegistryHolder<Block> COCONUT_FENCE_GATE = register("coconut_fence_gate",() ->new FenceGateBlock(
            ModBlockSetTypes.COCONUT_WOOD_TYPE,
            blockProps()
            .mapColor(COCONUT_PLANKS.get().defaultMapColor())
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0f,3.0f)
            .ignitedByLava()
    ));
    public static final RegistryHolder<Block> COCONUT_DOOR = register("coconut_door",() ->new DoorBlock(
            ModBlockSetTypes.COCONUT_BLOCK_SET,
            blockProps()
            .mapColor(COCONUT_PLANKS.get().defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0f)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
    ));
    public static final RegistryHolder<Block> COCONUT_TRAPDOOR = register("coconut_trapdoor",() ->new TrapDoorBlock(
            ModBlockSetTypes.COCONUT_BLOCK_SET,
            blockProps()
            .mapColor(COCONUT_PLANKS.get().defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0f)
            .noOcclusion()
            .isValidSpawn(ModBlocks::never)
            .ignitedByLava()
    ));
    public static final RegistryHolder<Block> COCONUT_PRESSURE_PLATE = register("coconut_pressure_plate",() ->new PressurePlateBlock(
            ModBlockSetTypes.COCONUT_BLOCK_SET,
            blockProps()
                    .mapColor(COCONUT_PLANKS.get().defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(0.5f)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
    ));
    public static final RegistryHolder<Block> COCONUT_BUTTON = register("coconut_button",() ->woodenButton(ModBlockSetTypes.COCONUT_BLOCK_SET));
    public static final RegistryHolder<Block> COCONUT_SIGN = register("coconut_sign", () -> new StandingSignBlock(ModBlockSetTypes.COCONUT_WOOD_TYPE, blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .strength(1.0f)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> COCONUT_WALL_SIGN = register("coconut_wall_sign",() -> new WallSignBlock(ModBlockSetTypes.COCONUT_WOOD_TYPE, dropLike(ModBlocks.COCONUT_SIGN).mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> COCONUT_HANGING_SIGN = register("coconut_hanging_sign", () -> new CeilingHangingSignBlock(ModBlockSetTypes.COCONUT_WOOD_TYPE, blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> COCONUT_WALL_HANGING_SIGN = register("coconut_wall_hanging_sign",() -> new WallHangingSignBlock(ModBlockSetTypes.COCONUT_WOOD_TYPE, dropLike(ModBlocks.COCONUT_HANGING_SIGN)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> COCONUT_CABINET = registerCabinet("coconut_cabinet");
    public static final RegistryHolder<Block> COCONUT_LEAF_CARPET = register("coconut_leaf_carpet",() ->new CarpetBlock(blockProps().mapColor(MapColor.COLOR_GREEN).strength(0.1f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.MOSS_CARPET).pushReaction(PushReaction.POPPED)));

    //----------------- Mango -----------
    public static final RegistryHolder<Block> MANGO_SAPLING = register("mango_sapling",() ->new SaplingBlock(ModFeatures.MANGO,copy(OAK_SAPLING)));
    public static final RegistryHolder<Block> POTTED_MANGO_SAPLING = register("potted_mango_sapling",() ->flowerPot(ModBlocks.MANGO_SAPLING.get()));
    public static final RegistryHolder<Block> MANGO_LEAVES = register("mango_leaves",() ->new MangoLeavesBlock(copy(Blocks.OAK_LEAVES)));
    public static final RegistryHolder<Block> STACKABLE_MANGO_BLOCK = register("stackable_mango_block",() -> new StackableMangoBlock(blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> HANGING_MANGO_BLOCK = register("mango_block",() ->new HangingMangoBlock(
            blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .strength(1.0F)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .pushReaction(PushReaction.POPPED)
                    .noOcclusion()
                    .instabreak()
                    .randomTicks()));

    public static final RegistryHolder<Block> MANGO_LOG = register("mango_log",() -> log(MapColor.COLOR_BROWN,MapColor.COLOR_YELLOW));
    public static final RegistryHolder<Block> MANGO_WOOD = register("mango_wood",() ->new RotatedPillarBlock(blockProps().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> STRIPPED_MANGO_LOG = register("stripped_mango_log",() -> log(MapColor.COLOR_YELLOW,MapColor.COLOR_YELLOW));
    public static final RegistryHolder<Block> STRIPPED_MANGO_WOOD = register("stripped_mango_wood",() -> new RotatedPillarBlock(blockProps().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> MANGO_PLANKS = register("mango_planks",() -> new Block(blockProps()
            .mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASS).strength(2.0f,3.0f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> MANGO_STAIRS = register("mango_stairs",() ->new StairBlock(MANGO_PLANKS.get().defaultBlockState(),copy(MANGO_PLANKS.get())));
    public static final RegistryHolder<Block> MANGO_SLAB = register("mango_slab",() ->new SlabBlock(copy(MANGO_PLANKS.get())));
    public static final RegistryHolder<Block> MANGO_FENCE = register("mango_fence",() ->new FenceBlock(copy(MANGO_PLANKS.get())));
    public static final RegistryHolder<Block> MANGO_FENCE_GATE = register("mango_fence_gate",() ->new FenceGateBlock(
            ModBlockSetTypes.MANGO_WOOD_TYPE,
            blockProps()
            .mapColor(MANGO_PLANKS.get().defaultMapColor())
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0f,3.0f)
            .ignitedByLava()
    ));
    public static final RegistryHolder<Block> MANGO_DOOR = register("mango_door",() ->new DoorBlock(
            ModBlockSetTypes.MANGO_BLOCK_SET,
            blockProps()
            .mapColor(MANGO_PLANKS.get().defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0f)
            .noOcclusion()
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
    ));
    public static final RegistryHolder<Block> MANGO_TRAPDOOR = register("mango_trapdoor",() ->new TrapDoorBlock(
            ModBlockSetTypes.MANGO_BLOCK_SET,
            blockProps()
            .mapColor(MANGO_PLANKS.get().defaultMapColor())
            .instrument(NoteBlockInstrument.BASS)
            .strength(3.0f)
            .noOcclusion()
            .isValidSpawn(ModBlocks::never)
            .ignitedByLava()
    ));
    public static final RegistryHolder<Block> MANGO_PRESSURE_PLATE = register("mango_pressure_plate",() ->new PressurePlateBlock(
            ModBlockSetTypes.MANGO_BLOCK_SET,
            blockProps()
                    .mapColor(MANGO_PLANKS.get().defaultMapColor())
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(0.5f)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
    ));
    public static final RegistryHolder<Block> MANGO_BUTTON = register("mango_button",() ->woodenButton(ModBlockSetTypes.MANGO_BLOCK_SET));
    public static final RegistryHolder<Block> MANGO_SIGN = register("mango_sign",() -> new StandingSignBlock(ModBlockSetTypes.MANGO_WOOD_TYPE, blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> MANGO_WALL_SIGN = register("mango_wall_sign",() -> new WallSignBlock(ModBlockSetTypes.MANGO_WOOD_TYPE, dropLike(ModBlocks.MANGO_SIGN)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> MANGO_HANGING_SIGN = register("mango_hanging_sign",() -> new CeilingHangingSignBlock(ModBlockSetTypes.MANGO_WOOD_TYPE, blockProps()
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> MANGO_WALL_HANGING_SIGN = register("mango_wall_hanging_sign", () -> new WallHangingSignBlock(ModBlockSetTypes.MANGO_WOOD_TYPE, dropLike(ModBlocks.MANGO_HANGING_SIGN)
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .forceSolidOn()
                    .instrument(NoteBlockInstrument.BASS)
                    .noCollision()
                    .strength(1.0f)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)
                    .ignitedByLava()));
    public static final RegistryHolder<Block> MANGO_CABINET = registerCabinet("mango_cabinet");



    //Papaya
    public static final RegistryHolder<Block> PAPAYA_LOG = register("papaya_log",() ->new PapayaLogBlock(blockProps().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.NETHER_WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> STRIPPED_PAPAYA_LOG = register("stripped_papaya_log",() ->log(MapColor.COLOR_CYAN,MapColor.COLOR_CYAN));
    public static final RegistryHolder<Block> PAPAYA_WOOD = register("papaya_wood",() ->new RotatedPillarBlock(blockProps().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> STRIPPED_PAPAYA_WOOD = register("stripped_papaya_wood",() ->new RotatedPillarBlock(blockProps().mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
    public static final RegistryHolder<Block> PAPAYA_LEAVES = register("papaya_leaves",() ->new PapayaLeavesBlock(blockProps()
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.AZALEA_LEAVES)
            .noOcclusion()
            .isValidSpawn(ModBlocks::ocelotOrParrot)
            .isSuffocating((b,a,c) -> false)
            .isViewBlocking((b,a,c,d) -> false)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor((b,a,c) -> false)));

    public static final RegistryHolder<Block> PAPAYA_LEAVES_STEM = register("papaya_leaves_stem",() -> new PapayaLeavesStemBlock(copy(PAPAYA_LEAVES.get())));

    public static final RegistryHolder<Block> WALL_PAPAYA_LEAVES = register("wall_papaya_leaves",() ->new WallPapayaLeavesBlock(blockProps()
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.AZALEA_LEAVES)
            .noOcclusion()
            .isValidSpawn(ModBlocks::ocelotOrParrot)
            .isSuffocating((b,a,c) -> false)
            .isViewBlocking((b,a,c,d) -> false)
            .ignitedByLava()
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor((b,a,c) -> false)));

    public static final RegistryHolder<Block> BUDDING_PAPAYA_FLOWER = register("budding_papaya_flower",() ->new BuddingPapayaFlowerBlock(blockProps()
            .mapColor(MapColor.PLANT)
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.SPORE_BLOSSOM)
            .instabreak()
            .noCollision()
            .randomTicks()
            .pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> PAPAYA = register("papaya",() ->new PapayaBlock(blockProps().mapColor(MapColor.PLANT).randomTicks().strength(0.2F, 3.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> PAPAYA_FLOWER = register("papaya_flower",() ->new PapayaFlowerBlock(blockProps()
            .mapColor(MapColor.PLANT)
            .noCollision()
            .instabreak()
            .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.SPORE_BLOSSOM)
            .pushReaction(PushReaction.POPPED)
            .emissiveRendering(blockState -> blockState.getValue(PapayaFlowerBlock.LIT))
            .lightLevel(blockstate -> blockstate.getValue(PapayaFlowerBlock.LIT) ? 1 : 0)
    ));
    public static final RegistryHolder<Block> WALL_PAPAYA_FLOWER = register("wall_papaya_flower",() -> new WallPapayaFlowerBlock(copy(PAPAYA_FLOWER.get())));

    public static final RegistryHolder<Block> PAPAYA_SAPLING = register("papaya_sapling",() ->new SaplingBlock(ModFeatures.PAPAYA, blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.GRASS).pushReaction(PushReaction.POPPED)));
    public static final RegistryHolder<Block> PAPAYA_CROP = register("papaya_crop",() ->new PapayaCropBlock(blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(net.minecraft.world.level.block.sounds.BlockSoundSets.CROP).pushReaction(PushReaction.POPPED)));

    public static final RegistryHolder<Block> STACKABLE_PAPAYA = register("stackable_papaya",() -> new StackablePapayaBlock(copy(ModBlocks.LIME_BLOCK.get()), () -> ModItems.PAPAYA.get()));
    public static final RegistryHolder<Block> STACKABLE_RAW_PAPAYA = register("stackable_raw_papaya",() -> new StackablePapayaBlock(copy(ModBlocks.LIME_BLOCK.get()),() -> ModItems.RAW_PAPAYA.get()));

    //Cauldron
    public static final RegistryHolder<Block> FERMENTED_FISH_CAULDRON = register("fermented_fish_cauldron",() ->new FermentedFishCauldronBlock(copy(CAULDRON)));
    public static final RegistryHolder<Block> COCONUT_CAULDRON = register("coconut_cauldron",() ->new CoconutCauldron(copy(CAULDRON)));
    public static final RegistryHolder<Block> COCONUT_MILK_CAULDRON = register("coconut_milk_cauldron",() ->new CoconutMilkCauldron(copy(CAULDRON)));


    // 🌿 BASIL 🌿
    public static final RegistryHolder<Block> BASIL = register("basil",() ->new BasilCropBlock(copy(Blocks.POTATOES),ModLootTables.BASIL_HARVEST,ModLootTables.BASIL_SHEARS){
        @Override
        protected ItemLike getBaseSeedId() {
            return ModItems.BASIL.get();
        }
    });

    public static final RegistryHolder<Block> BUDDING_BUTTERFLY_PEA_BLOCK = register("budding_butterfly_pea",createButterflyPeaBlock());
    public static final RegistryHolder<Block> BUTTERFLY_PEA_BLOCK = register("butterfly_pea_vine",() ->new ButterflyPeaVineBlock(copy(WHEAT).mapColor(MapColor.PLANT)));
    public static final RegistryHolder<Block> BUTTERFLY_PEA_WALL = register("butterfly_pea_wall",() -> new WallFlowerBlock(copy(SPORE_BLOSSOM),MobEffects.INSTANT_HEALTH,1));

    public static final RegistryHolder<Block> DURIAN_CAKE = register("durian_cake",() -> new DurianCakeBlock(copy(CAKE)));
    public static final RegistryHolder<Block> CANDLE_DURIAN_CAKE = register("candle_durian_cake",() ->new CandleDurianCakeBlock(CANDLE,copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> WHITE_CANDLE_DURIAN_CAKE = register("white_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.WHITE),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> ORANGE_CANDLE_DURIAN_CAKE = register("orange_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.ORANGE),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> MAGENTA_CANDLE_DURIAN_CAKE = register("magenta_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.MAGENTA),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> LIGHT_BLUE_CANDLE_DURIAN_CAKE = register("light_blue_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.LIGHT_BLUE),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> YELLOW_CANDLE_DURIAN_CAKE = register("yellow_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.YELLOW),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> LIME_CANDLE_DURIAN_CAKE = register("lime_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.LIME),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> PINK_CANDLE_DURIAN_CAKE = register("pink_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.PINK),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> GRAY_CANDLE_DURIAN_CAKE = register("gray_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.GRAY),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> LIGHT_GRAY_CANDLE_DURIAN_CAKE = register("light_gray_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.LIGHT_GRAY),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> CYAN_CANDLE_DURIAN_CAKE = register("cyan_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.CYAN),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> PURPLE_CANDLE_DURIAN_CAKE = register("purple_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.PURPLE),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> BLUE_CANDLE_DURIAN_CAKE = register("blue_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.BLUE),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> BROWN_CANDLE_DURIAN_CAKE = register("brown_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.BROWN),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> GREEN_CANDLE_DURIAN_CAKE = register("green_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.GREEN),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> RED_CANDLE_DURIAN_CAKE = register("red_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.RED),copy(CANDLE_CAKE)));
    public static final RegistryHolder<Block> BLACK_CANDLE_DURIAN_CAKE = register("black_candle_durian_cake",() ->new CandleDurianCakeBlock(DYED_CANDLE.pick(net.minecraft.world.item.DyeColor.BLACK),copy(CANDLE_CAKE)));


    //Feast
    public static final RegistryHolder<Block> SOMTAM_FEAST = register("somtam_feast",createSomtamFeast());
    public static final RegistryHolder<Block> LARB_FEAST = register("larb_feast",createLarbFeast());
    public static final RegistryHolder<Block> CRAB_FRIED_RICE_FEAST = register("crab_fried_rice_feast",createCrabFriedRice());

    public static final RegistryHolder<Block> MANGO_CHEESECAKE = register("mango_cheesecake",createPieBlock(() -> copy(CAKE), () -> ModItems.MANGO_CHEESECAKE_SLICE.get()));
    public static final RegistryHolder<Block> COCONUT_PIE = register("coconut_pie",createCoconutPieBlock());
    public static final RegistryHolder<Block> HONEY_COCONUT_PIE = register("honey_coconut_pie",createHoneyCoconutPieBlock(() -> copy(CAKE)));

    public static final RegistryHolder<Block> PHAT_KAPHRAO_FEAST = register("phat_kaphrao_feast",createPhatKaphraoBlock());
    public static final RegistryHolder<Block> MANGO_STICKY_RICE_FEAST = register("mango_sticky_rice_feast",createMangoStickyRiceBlock());
    public static final RegistryHolder<Block> OMELETTE_FEAST = register("omelette",createOmeletteBlock(() -> ModItems.OMELETTE.get()));
    public static final RegistryHolder<Block> BASIL_OMELETTE_FEAST = register("basil_omelette",createOmeletteBlock(() -> ModItems.BASIL_OMELETTE.get()));
    public static final RegistryHolder<Block> PINEAPPLE_FRIED_RICE_FEAST = register("pineapple_fried_rice_feast",createPineappleFeastBlock());
    public static final RegistryHolder<Block> DURIAN_SLICE_FEAST = register("durian_slice_feast",createDurianSliceFeastBlock());

    public static RegistryHolder<Block> registerCabinet(String id){
        RegistryHolder<Block> block = register(id, cabinetBlock(() -> blockProps().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.5f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava()));
        CABINET.add(block);
        return block;
    }

    public static RegistryHolder<Block> registerCrate(String id){
        RegistryHolder<Block> block = register(id,() -> new Block(copy(Blocks.OAK_PLANKS).destroyTime(2.0f).explosionResistance(3.0f).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD)));
        CRATES.add(block);
        return block;
    }

    public static RegistryHolder<Block> register(String id, Supplier<Block> block) {
        return BLOCK.register(id, block);
    }

    public static void init() {
    }

    // ===== Thay cho các hàm @ExpectPlatform và BlocksAccessor của bản gốc =====

    private static Block log(MapColor top, MapColor side) {
        return new RotatedPillarBlock(blockProps()
                .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? top : side)
                .instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).ignitedByLava());
    }

    private static Block flowerPot(Block plant) {
        return new FlowerPotBlock(plant, blockProps().instabreak().noOcclusion().pushReaction(PushReaction.POPPED));
    }

    private static Block woodenButton(BlockSetType type) {
        return new ButtonBlock(type, 30, blockProps().noCollision().strength(0.5F).pushReaction(PushReaction.POPPED));
    }

    private static Boolean ocelotOrParrot(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> type) {
        return type == EntityTypes.OCELOT || type == EntityTypes.PARROT;
    }

    private static Boolean never(BlockState state, BlockGetter level, BlockPos pos, EntityType<?> type) {
        return false;
    }

    private static Supplier<Block> wildCrop(Holder<MobEffect> effect, int duration, BlockBehaviour.Properties properties) {
        return () -> new WildCropBlock(effect, duration, properties);
    }

    private static Supplier<Block> createSomtamFeast() { return () -> new SomtamFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createLarbFeast() { return () -> new LarbFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createCrabFriedRice() { return () -> new CrabFriedRiceFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createCoconutPieBlock() { return () -> new CoconutPieBlock(copy(CAKE)); }
    private static Supplier<Block> createPhatKaphraoBlock() { return () -> new PhatKaphraoFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createMangoStickyRiceBlock() { return () -> new MangoStickyRiceFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createOmeletteBlock(Supplier<Item> serving) { return () -> new OmeletteFeastBlock(copy(CAKE), serving); }
    private static Supplier<Block> createPineappleFeastBlock() { return () -> new PineappleFriedRiceFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createDurianSliceFeastBlock() { return () -> new DurianSliceFeastBlock(copy(CAKE)); }
    private static Supplier<Block> createButterflyPeaBlock() { return () -> new BuddingButterflyPeaBlock(copy(WHEAT).mapColor(MapColor.PLANT)); }
    private static Supplier<Block> cabinetBlock(Supplier<BlockBehaviour.Properties> properties) { return () -> new CabinetBlock(properties.get()); }
    private static Supplier<Block> createBuddingPepperBlock(Supplier<BlockBehaviour.Properties> properties) { return () -> new BuddingPepperBlock(properties.get()); }
    private static Supplier<Block> createPieBlock(Supplier<BlockBehaviour.Properties> properties, Supplier<Item> slice) { return () -> new PieBlock(properties.get(), slice); }
    private static Supplier<Block> createHoneyCoconutPieBlock(Supplier<BlockBehaviour.Properties> properties) { return () -> new HoneyCoconutPieBlock(properties.get()); }
}
