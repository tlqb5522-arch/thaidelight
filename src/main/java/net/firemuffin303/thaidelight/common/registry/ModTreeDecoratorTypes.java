package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.world.feature.PapayaDecorator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class ModTreeDecoratorTypes {
    public static final TreeDecoratorType<PapayaDecorator> TREE_DECORATOR_PAPAYA = Registry.register(BuiltInRegistries.TREE_DECORATOR_TYPE,
            ThaiDelight.modid("papaya"), new TreeDecoratorType<>(PapayaDecorator.CODEC));

    public static void init() {
    }
}
