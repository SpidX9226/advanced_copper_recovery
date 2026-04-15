package io.github.spidx_9226.advanced_copper_mod.init;

import net.minecraft.stats.RecipeBook;
import net.minecraft.world.inventory.RecipeBookType;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ACRecipeBookType {
    public static final EnumProxy<RecipeBookType> FUSION =
            new EnumProxy<>(RecipeBookType.class);

    public static RecipeBookType getFusion() {
        return FUSION.getValue();
    }
}
