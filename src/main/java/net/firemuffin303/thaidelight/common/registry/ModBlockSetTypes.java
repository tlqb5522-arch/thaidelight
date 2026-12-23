package net.firemuffin303.thaidelight.common.registry;

import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ModBlockSetTypes {
    public static final BlockSetType DURIAN_BLOCK_SET = BlockSetTypeBuilder.copyOf(BlockSetType.DEFAULT_WOOD).build();
    public static final BlockSetType MANGO_BLOCK_SET = BlockSetTypeBuilder.copyOf(BlockSetType.DEFAULT_WOOD).build();
    public static final BlockSetType COCONUT_BLOCK_SET = BlockSetTypeBuilder.copyOf(BlockSetType.DEFAULT_WOOD).build();

    public static final WoodType DURIAN_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK).build(ThaiDelight.modid("durian"), DURIAN_BLOCK_SET);
    public static final WoodType MANGO_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK).build(ThaiDelight.modid("mango"), MANGO_BLOCK_SET);
    public static final WoodType COCONUT_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK).build(ThaiDelight.modid("coconut"), COCONUT_BLOCK_SET);

    public static void init() {
    }
}
