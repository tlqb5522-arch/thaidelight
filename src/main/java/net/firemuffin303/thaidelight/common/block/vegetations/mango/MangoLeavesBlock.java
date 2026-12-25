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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/** Lá xoài: chỉ mặt quay xuống đất ra hoa, rồi đậu một quả xoài treo ngay bên dưới. */
public class MangoLeavesBlock extends TintedParticleLeavesBlock implements BonemealableBlock {
    public static final BooleanProperty FLOWERING = BooleanProperty.create("flowering");

    public MangoLeavesBlock(Properties properties) {
        super(0.01F, properties);
        this.registerDefaultState(this.defaultBlockState().setValue(FLOWERING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FLOWERING);
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return true;
    }

    @Override
    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        if (this.decaying(blockState)) {
            super.randomTick(blockState, serverLevel, blockPos, randomSource);
        } else if (randomSource.nextInt(6) == 0) {
            this.advance(blockState, serverLevel, blockPos, randomSource);
        }
    }

    private void advance(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        boolean flowering = blockState.getValue(FLOWERING);
        if (!hasRoomBelow(serverLevel, blockPos)) {
            if (flowering) serverLevel.setBlock(blockPos, blockState.setValue(FLOWERING, false), 2);
        } else if (!flowering) {
            serverLevel.setBlock(blockPos, blockState.setValue(FLOWERING, true), 2);
        } else {
            serverLevel.setBlockAndUpdate(blockPos.below(), ModBlocks.HANGING_MANGO_BLOCK.get().defaultBlockState()
                    .setValue(HangingMangoBlock.AGE, 0)
                    .setValue(HangingMangoBlock.FACING, Direction.Plane.HORIZONTAL.getRandomDirection(randomSource)));
            serverLevel.setBlock(blockPos, blockState.setValue(FLOWERING, false), 2);
        }
    }

    // Dưới lá là ô trống và bốn ô cạnh ô đó chưa có quả, để quả không mọc san sát.
    private static boolean hasRoomBelow(LevelReader levelReader, BlockPos blockPos) {
        BlockPos below = blockPos.below();
        if (!levelReader.getBlockState(below).isAir()) return false;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (levelReader.getBlockState(below.relative(direction)).is(ModBlocks.HANGING_MANGO_BLOCK.get())) return false;
        }
        return true;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader levelReader, BlockPos blockPos, BlockState blockState, BonemealSource bonemealSource) {
        return hasRoomBelow(levelReader, blockPos);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource randomSource, BlockPos blockPos, BlockState blockState, BonemealSource bonemealSource) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel serverLevel, RandomSource randomSource, BlockPos blockPos, BlockState blockState, BonemealSource bonemealSource) {
        this.advance(blockState, serverLevel, blockPos, randomSource);
    }
}
