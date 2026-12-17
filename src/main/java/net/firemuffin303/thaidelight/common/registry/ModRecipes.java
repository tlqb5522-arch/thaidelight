package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.recipe.mortar.MortarRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class ModRecipes {
    public static final RecipeType<MortarRecipe> MORTAR = Registry.register(BuiltInRegistries.RECIPE_TYPE, ThaiDelight.modid("mortar"),
            new RecipeType<MortarRecipe>() {
                @Override
                public String toString() {
                    return ThaiDelight.MOD_ID + ":mortar";
                }
            });
    public static final RecipeSerializer<MortarRecipe> MORTAR_SERIALIZER = Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, ThaiDelight.modid("mortar"),
            new RecipeSerializer<>(MortarRecipe.CODEC, MortarRecipe.STREAM_CODEC));
    // 26.3 bắt buộc mỗi công thức có nhóm sổ công thức, dù cối giã không có sổ
    public static final RecipeBookCategory MORTAR_BOOK_CATEGORY = Registry.register(BuiltInRegistries.RECIPE_BOOK_CATEGORY, ThaiDelight.modid("mortar"),
            new RecipeBookCategory());

    public static void init() {
    }
}
