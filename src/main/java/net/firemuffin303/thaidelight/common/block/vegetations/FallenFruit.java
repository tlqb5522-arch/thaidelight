package net.firemuffin303.thaidelight.common.block.vegetations;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

/** Quả tự rụng có 30% thành Quả hỏng của Garden Delight; không cài Garden thì không có quả hỏng. */
public final class FallenFruit {
    private static final Identifier ROTTEN_FRUIT = Identifier.fromNamespaceAndPath("gardendelight", "rotten_fruit");
    private static final float ROT_CHANCE = 0.3F;

    private FallenFruit() {
    }

    /** Quả hỏng nếu lần này xui, rỗng nếu quả còn lành. */
    public static ItemStack rollRotten(RandomSource random, ItemLike fruit) {
        if (random.nextFloat() >= ROT_CHANCE) return ItemStack.EMPTY;
        ItemStack rotten = BuiltInRegistries.ITEM.getOptional(ROTTEN_FRUIT).map(ItemStack::new).orElse(ItemStack.EMPTY);
        // Tên kèm loại quả ("Xoài hỏng"); khóa dịch nằm trong Garden Delight.
        if (!rotten.isEmpty()) {
            rotten.set(DataComponents.ITEM_NAME, Component.translatable("item.gardendelight.rotten_fruit.of", new ItemStack(fruit).getItemName()));
        }
        return rotten;
    }
}
