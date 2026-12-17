package net.firemuffin303.thaidelight.common.block.cauldron;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.core.cauldron.CauldronInteractions;
import net.firemuffin303.thaidelight.common.registry.ModCauldronInteraction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.LayeredCauldronBlock;

public class CoconutMilkCauldron extends LayeredCauldronBlock {

    public CoconutMilkCauldron(Properties properties) {
        super(Biome.Precipitation.NONE,CauldronInteractions.EMPTY,properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(LEVEL, 1));
    }


    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        InteractionResult result = ModCauldronInteraction.use(ModCauldronInteraction.COCONUT_MILK, blockState, level, blockPos, player, interactionHand, itemStack);
        return result != null ? result : super.useItemOn(itemStack, blockState, level, blockPos, player, interactionHand, blockHitResult);
    }

    @Override
    public Item asItem() {
        return Items.CAULDRON;
    }
}
