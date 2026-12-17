package net.firemuffin303.thaidelight.common.block.vegetations.durian;

import net.minecraft.world.level.block.BonemealSource;
import net.firemuffin303.thaidelight.common.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

public class DurianLeaveBlock extends TintedParticleLeavesBlock implements BonemealableBlock {
    public DurianLeaveBlock(Properties properties) {
        super(0.01F, properties);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader levelReader, BlockPos blockPos, BlockState blockState, BonemealSource bonemealSource) {
        return levelReader.getBlockState(blockPos.below()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource randomSource, BlockPos blockPos, BlockState blockState, BonemealSource bonemealSource) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel serverLevel, RandomSource randomSource, BlockPos blockPos, BlockState blockState, BonemealSource bonemealSource) {
        serverLevel.setBlock(blockPos.below(), ModBlocks.DURIAN_FLOWER.get().defaultBlockState().setValue(DurianFlowerBlock.HANGING,true), 2);
    }
}
