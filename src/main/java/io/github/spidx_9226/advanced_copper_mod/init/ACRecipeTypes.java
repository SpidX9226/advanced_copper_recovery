package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.util.FusionRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ACRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPE = DeferredRegister.create(Registries.RECIPE_TYPE, AdvancedCopperMod.MOD_ID);
    public static final Supplier<RecipeType<FusionRecipe>> FUSION = RECIPE_TYPE.register(
            "fusion",
            RecipeType::simple
    );
}