package net.firemuffin303.thaidelight.common.recipe.mortar;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.firemuffin303.thaidelight.common.menu.MortarInput;
import net.firemuffin303.thaidelight.common.registry.ModRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Optional;

/**
 * Công thức cối giã (gộp MortarRecipe/RegularMortarRecipe/MortarSerializer của bản gốc).
 * 1–4 nguyên liệu không theo thứ tự + một ô vật chứa (bát, chai...) tùy chọn.
 * Bản 26.3 không có sổ công thức cho cối giã.
 */
public class MortarRecipe implements Recipe<MortarInput> {
    private final String group;
    private final MortarRecipeBookTab tab;
    private final List<Ingredient> ingredients;
    private final Optional<Ingredient> container;
    private final ItemStackTemplate result;
    private PlacementInfo placementInfo;

    public MortarRecipe(String group, MortarRecipeBookTab tab, List<Ingredient> ingredients, Optional<Ingredient> container, ItemStackTemplate result) {
        this.group = group;
        this.tab = tab;
        this.ingredients = ingredients;
        this.container = container;
        this.result = result;
    }

    public List<Ingredient> ingredients() {
        return ingredients;
    }

    public Optional<Ingredient> container() {
        return container;
    }

    public ItemStackTemplate result() {
        return result;
    }

    public MortarRecipeBookTab getRecipeBookTab() {
        return tab;
    }

    @Override
    public boolean matches(MortarInput input, Level level) {
        StackedItemContents contents = new StackedItemContents();
        int count = 0;
        for (int i = 0; i < 4; i++) {
            ItemStack stack = input.getItem(i);
            if (!stack.isEmpty()) {
                contents.accountStack(stack, 1);
                count++;
            }
        }
        boolean containerOk = container.map(c -> c.test(input.getItem(4))).orElse(input.getItem(4).isEmpty());
        return count == ingredients.size() && contents.canCraft(this, null) && containerOk;
    }

    @Override
    public ItemStack assemble(MortarInput input) {
        return result.create();
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return group;
    }

    @Override
    public RecipeSerializer<? extends Recipe<MortarInput>> getSerializer() {
        return ModRecipes.MORTAR_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<MortarInput>> getType() {
        return ModRecipes.MORTAR;
    }

    @Override
    public List<RecipeDisplay> display() {
        return List.of();
    }

    @Override
    public PlacementInfo placementInfo() {
        if (placementInfo == null) {
            placementInfo = PlacementInfo.create(ingredients);
        }
        return placementInfo;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return ModRecipes.MORTAR_BOOK_CATEGORY;
    }

    public static final MapCodec<MortarRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            Codec.STRING.optionalFieldOf("group", "").forGetter(MortarRecipe::group),
            MortarRecipeBookTab.CODEC.optionalFieldOf("category", MortarRecipeBookTab.MISC).forGetter(MortarRecipe::getRecipeBookTab),
            Ingredient.CODEC.listOf(1, 4).fieldOf("ingredients").forGetter(MortarRecipe::ingredients),
            Ingredient.CODEC.optionalFieldOf("container").forGetter(MortarRecipe::container),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(MortarRecipe::result)
    ).apply(inst, MortarRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MortarRecipe> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, MortarRecipe::group,
            MortarRecipeBookTab.STREAM_CODEC, MortarRecipe::getRecipeBookTab,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), MortarRecipe::ingredients,
            ByteBufCodecs.optional(Ingredient.CONTENTS_STREAM_CODEC), MortarRecipe::container,
            ItemStackTemplate.STREAM_CODEC, MortarRecipe::result,
            MortarRecipe::new);
}
