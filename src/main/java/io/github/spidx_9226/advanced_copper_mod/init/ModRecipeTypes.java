package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.util.FusionRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, AdvancedCopperMod.MOD_ID);

    public static final Supplier<RecipeType<FusionRecipe>> FUSION =
            RECIPE_TYPES.register(
                    "fusion", RecipeType::simple
            );

    public static void register(IEventBus eventBus) {
        RECIPE_TYPES.register(eventBus);
    }
}
