package net.firemuffin303.thaidelight.common.registry;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.cauldron.CauldronInteractions;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;

import net.firemuffin303.thaidelight.common.block.cauldron.FermentedFishCauldronBlock;
import net.firemuffin303.thaidelight.common.block.cauldron.CoconutCauldron;
import net.firemuffin303.thaidelight.common.block.cauldron.CoconutMilkCauldron;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.Map;

import static net.minecraft.core.cauldron.CauldronInteraction.*;

public class ModCauldronInteraction {
    public static final Map<Item, CauldronInteraction> FERMENTED_FISH = new HashMap<>();
    public static final Map<Item, CauldronInteraction> COCONUT = new HashMap<>();
    public static final Map<Item, CauldronInteraction> COCONUT_MILK = new HashMap<>();

    public static CauldronInteraction MAKE_FERMENTED_FISH = ((blockState, level, blockPos, player, interactionHand, itemStack) -> {
        if(!level.isClientSide()) {
            if(!player.isCreative()){
                itemStack.shrink(1);
            }
            level.setBlockAndUpdate(blockPos,ModBlocks.FERMENTED_FISH_CAULDRON.get().defaultBlockState()
                    .setValue(FermentedFishCauldronBlock.FERMENT,0)
                    .setValue(FermentedFishCauldronBlock.LEVEL,blockState.getValue(LayeredCauldronBlock.LEVEL)));
            level.playSound(null,blockPos, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS,1.0f,1.0f);
            level.gameEvent(null, GameEvent.FLUID_PLACE,blockPos);
        }
        return InteractionResult.SUCCESS;
    });

    public static CauldronInteraction SET_COCONUT_CAULDRON = (blockState, level, blockPos, player, interactionHand, itemStack) -> {
        if(!player.isCreative()){
            if(itemStack.getCraftingRemainder() != null){
                player.setItemInHand(interactionHand, ItemUtils.createFilledResult(itemStack,player,itemStack.getCraftingRemainder().create()));
            }else{
                itemStack.shrink(1);
            }
        }

        level.setBlockAndUpdate(blockPos,ModBlocks.COCONUT_CAULDRON.get().defaultBlockState());
        level.playSound(null,blockPos,SoundEvents.COMPOSTER_FILL,SoundSource.BLOCKS,0.5f,1.0f);
        level.gameEvent(null,GameEvent.BLOCK_CHANGE,blockPos);
        return InteractionResult.SUCCESS;
    };

    public static CauldronInteraction INSERT_COCONUT = (blockState, level, blockPos, player, interactionHand, itemStack) -> {
        int cauldronLevel = blockState.getValue(CoconutCauldron.LEVEL);
        if(itemStack.is(ModTags.COCONUT)){
            if(!player.isCreative()){
                if(itemStack.getCraftingRemainder() != null){
                    player.setItemInHand(interactionHand, ItemUtils.createFilledResult(itemStack,player,itemStack.getCraftingRemainder().create()));
                }else{
                    itemStack.shrink(1);
                }

            }
            level.setBlockAndUpdate(blockPos,
                    blockState.setValue(CoconutCauldron.LEVEL,cauldronLevel+1));
            level.playSound(null,blockPos,SoundEvents.COMPOSTER_FILL,SoundSource.BLOCKS,0.8f,1.0f);
            level.gameEvent(null,GameEvent.BLOCK_CHANGE,blockPos);

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.TRY_WITH_EMPTY_HAND;
    };

    public static CauldronInteraction MAKE_COCONUT_MILK = ((blockState, level, blockPos, player, interactionHand, itemStack) ->{
        if(blockState.getValue(CoconutCauldron.LEVEL) == 3){
            return CauldronInteractions.emptyBucket(level,blockPos,player,interactionHand,itemStack,
                    ModBlocks.COCONUT_MILK_CAULDRON.get().defaultBlockState().setValue(CoconutMilkCauldron.LEVEL, 3),
                    SoundEvents.BUCKET_EMPTY);
        }
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    });



    static CauldronInteraction FERMENTED_FISH_BOTTLE = (blockState, level, blockPos, player, interactionHand, itemStack) -> {
        if(!level.isClientSide()){
            if(itemStack.is(Items.GLASS_BOTTLE) && blockState.getValue(FermentedFishCauldronBlock.FERMENT) == 2){
                level.setBlockAndUpdate(blockPos, Blocks.CAULDRON.defaultBlockState());

            }
        }
        return InteractionResult.SUCCESS;
    };

    /** Tra bảng tương tác riêng của vạc Thai's; không có thì để vạc vanilla xử lý (xô nước, xô dung nham...). */
    public static InteractionResult use(Map<Item, CauldronInteraction> map, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack stack) {
        CauldronInteraction interaction = map.get(stack.getItem());
        return interaction == null ? null : interaction.interact(state, level, pos, player, hand, stack);
    }

    public static void init(){

        FERMENTED_FISH.put(Items.BOWL,(blockState, level, blockPos, player, interactionHand, itemStack) -> {
            if(blockState.getValue(FermentedFishCauldronBlock.FERMENT) == 2){
                if(!level.isClientSide()){
                    Item item = itemStack.getItem();
                    player.setItemInHand(interactionHand, ItemUtils.createFilledResult(itemStack,player,new ItemStack(ModItems.FERMENTED_FISH.get(),1)));
                    player.awardStat(Stats.USE_CAULDRON);
                    player.awardStat(Stats.ITEM_USED.get(item));
                    FermentedFishCauldronBlock.lowerFillLevel(blockState,level,blockPos);
                    level.playSound(null,blockPos,SoundEvents.BOTTLE_FILL,SoundSource.BLOCKS,1.0f,1.0f);
                    level.gameEvent(null,GameEvent.FLUID_PICKUP,blockPos);

                }
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.TRY_WITH_EMPTY_HAND;
        });

        COCONUT.put(Items.BOWL,(blockState, level, blockPos, player, interactionHand, itemStack) -> {
            if(!level.isClientSide()){
                Item item = itemStack.getItem();
                player.setItemInHand(interactionHand, ItemUtils.createFilledResult(itemStack,player,new ItemStack(ModItems.COCONUT_SLICE.get(),1)));
                player.awardStat(Stats.USE_CAULDRON);
                player.awardStat(Stats.ITEM_USED.get(item));
                LayeredCauldronBlock.lowerFillLevel(blockState,level,blockPos);
                level.playSound(null,blockPos,SoundEvents.COMPOSTER_FILL,SoundSource.BLOCKS,1.0f,1.0f);
                level.gameEvent(null,GameEvent.FLUID_PICKUP,blockPos);
            }
            return InteractionResult.SUCCESS;
        });
        COCONUT.put(Items.WATER_BUCKET,MAKE_COCONUT_MILK);


        COCONUT_MILK.put(Items.GLASS_BOTTLE, (blockState, level, blockPos, player, interactionHand, itemStack) -> {
            if(!level.isClientSide()){
                Item item = itemStack.getItem();
                player.setItemInHand(interactionHand, ItemUtils.createFilledResult(itemStack,player,new ItemStack(ModItems.COCONUT_MILK_BOTTLE.get(),1)));
                player.awardStat(Stats.USE_CAULDRON);
                player.awardStat(Stats.ITEM_USED.get(item));
                CoconutMilkCauldron.lowerFillLevel(blockState,level,blockPos);
                level.playSound(null,blockPos,SoundEvents.BOTTLE_FILL,SoundSource.BLOCKS,1.0f,1.0f);
                level.gameEvent(null,GameEvent.FLUID_PICKUP,blockPos);
            }
            return InteractionResult.SUCCESS;
        });

    }
}
