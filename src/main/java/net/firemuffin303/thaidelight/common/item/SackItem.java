package net.firemuffin303.thaidelight.common.item;

import com.mojang.logging.LogUtils;
import net.firemuffin303.thaidelight.common.advancement.SackCatchTrigger;
import net.firemuffin303.thaidelight.common.registry.ModBlockEntityTypes;
import net.firemuffin303.thaidelight.common.registry.ModBlocks;
import net.firemuffin303.thaidelight.common.registry.ModCriteriaTriggers;
import net.firemuffin303.thaidelight.common.registry.ModItems;
import net.firemuffin303.thaidelight.util.PlatformUtil;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;
import java.util.function.Supplier;

public class SackItem extends BlockItem {
    public SackItem(Properties properties) {
        super(ModBlocks.SACK.get(),properties);
    }


    @Override
    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity) {
        return 1200;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {
        return ItemUseAnimation.BLOCK;
    }

    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        Level level = useOnContext.getLevel();
        BlockState blockState = level.getBlockState(useOnContext.getClickedPos());

        return super.useOn(useOnContext);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);
        if(isFull(itemStack)){
            return InteractionResult.PASS;
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        player.startUsingItem(interactionHand);
        return InteractionResult.CONSUME;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity) {
        return itemStack;
    }



    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }


    public static boolean isFull(ItemStack itemStack){
        if (!itemStack.is(ModItems.SACK.get())){
            return false;
        }

        if(!itemStack.has(DataComponents.CONTAINER)){
            return false;
        }

        List<ItemStack> itemStackList = itemStack.get(DataComponents.CONTAINER).nonEmptyStream().toList();
        if(itemStackList.isEmpty()){
            return false;
        }

        return itemStackList.size() >= 5 && itemStackList.stream().allMatch(itemStack1 -> {
                    return itemStack1.getCount() >= itemStack1.getMaxStackSize() && !itemStack1.isEmpty();
                }
        );
    }

    public static boolean onCatchingFallingBlock(ItemStack sackItem, Item item, ServerPlayer serverPlayer){
        ItemStack newStack = new ItemStack(item);

        List<ItemStack> newList = new ArrayList<>();
        List<ItemStack> itemStacks = sackItem.get(DataComponents.CONTAINER).stream().toList();

        for(int i = 0 ;i < 5;i++){
            if(i >= itemStacks.size()){
                newList.add(i,ItemStack.EMPTY);
                continue;
            }

            newList.add(i,itemStacks.get(i));
        }


        if(!newList.stream().allMatch(ItemStack::isEmpty)){
            boolean bl = newList.stream().anyMatch(itemStack -> ItemStack.isSameItemSameComponents(itemStack,newStack));
            if(!bl){
                return false;
            }

            for(int i = 0;i < 5;i++){
                ItemStack itemStack = newList.get(i);
                if(itemStack.isEmpty()){
                    newList.set(i,newStack);
                    break;
                }

                if(itemStack.getCount() < itemStack.getMaxStackSize()){
                    itemStack.grow(1);
                    break;
                }

            }

            sackItem.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(newList));
            ModCriteriaTriggers.SACK_CATCH.trigger(serverPlayer,newStack);
            return true;
        }

        newList.set(0,new ItemStack(item));
        sackItem.set(DataComponents.CONTAINER,ItemContainerContents.fromItems(newList));
        ModCriteriaTriggers.SACK_CATCH.trigger(serverPlayer,newStack);
        return true;
    }

}
