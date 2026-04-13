package io.github.spidx_9226.advanced_copper_mod.util;

import io.github.spidx_9226.advanced_copper_mod.init.ModRecipeTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;

public class FusionRecipe extends AbstractCookingRecipe {
    public FusionRecipe(String group, CookingBookCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) {
        super(group, category, ingredient, result, experience, cookingTime);
    }

    @Override
    protected Item furnaceIcon() {
        return Items.BLAST_FURNACE;
    }

    public RecipeSerializer<BlastingRecipe> getSerializer() {
        return RecipeSerializer.BLASTING_RECIPE;
    }

    public RecipeType<FusionRecipe> getType() {
        return ModRecipeTypes.FUSION.get();
    }

    public RecipeBookCategory recipeBookCategory() {
        RecipeBookCategory recipeBookCategory;
        switch (this.category()) {
            case BLOCKS:
                recipeBookCategory = RecipeBookCategories.BLAST_FURNACE_BLOCKS;
                break;
            case FOOD:
            case MISC:
                recipeBookCategory = RecipeBookCategories.BLAST_FURNACE_MISC;
                break;
            default:
                throw new MatchException((String)null, (Throwable)null);
        }

        return recipeBookCategory;
    }
}