package net.firemuffin303.thaidelight.common.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class ModBlockStateProperties {
    public static final EnumProperty<Direction> PAPAYA_LEAVES_FACING = EnumProperty.create("papaya_leaves_facing", Direction.class, Direction.UP,Direction.NORTH,Direction.EAST,Direction.WEST,Direction.SOUTH);

}
