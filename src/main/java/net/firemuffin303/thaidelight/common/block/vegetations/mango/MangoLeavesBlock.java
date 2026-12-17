package net.firemuffin303.thaidelight.common.block.vegetations.mango;

import net.minecraft.world.level.block.BonemealSource;
import net.firemuffin303.thaidelight.common.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MangoLeavesBlock extends TintedParticleLeavesBlock implements BonemealableBlock {
    public MangoLeavesBlock(Properties properties) {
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
        serverLevel.setBlock(blockPos.below(),
                ModBlocks.HANGING_MANGO_BLOCK.get().defaultBlockState()
                .setValue(HangingMangoBlock.AGE,0)
                        .setValue(HangingMangoBlock.FACING, Direction.Plane.HORIZONTAL.getRandomDirection(randomSource)), 2);
    }
}
