package io.github.spidx_9226.advanced_copper_mod.util;

import io.github.spidx_9226.advanced_copper_mod.init.ACRecipeTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import org.jetbrains.annotations.NotNull;

public class FusionRecipe extends AbstractCookingRecipe {
    public FusionRecipe(String group, CookingBookCategory category, Ingredient input, ItemStack result, float experience, int cookingTime) {
        super(group, category, input, result, experience, cookingTime);
    }

    @Override
    public RecipeSerializer<? extends AbstractCookingRecipe> getSerializer() {
        return null;
    }

    @Override
    public RecipeType<? extends AbstractCookingRecipe> getType() {
        return ACRecipeTypes.FUSION.get();
    }

    @Override
    public @NotNull RecipeBookCategory recipeBookCategory() {
        RecipeBookCategory bookCategory;
        switch (this.category()) {
            case BLOCKS -> bookCategory = RecipeBookCategories.FURNACE_BLOCKS;
            case FOOD -> bookCategory = RecipeBookCategories.FURNACE_FOOD;
            case MISC -> bookCategory = RecipeBookCategories.FURNACE_MISC;
            default -> throw new MatchException((String)null, (Throwable)null);
        }

        return bookCategory;
    }

    @Override
    protected @NotNull Item furnaceIcon() {
        return Items.FURNACE;
    }
}
