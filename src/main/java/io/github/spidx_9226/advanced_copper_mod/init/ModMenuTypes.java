package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.util.ProductionFurnaceMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, AdvancedCopperMod.MOD_ID);

    public static final Supplier<MenuType<ProductionFurnaceMenu>> PRODUCTION_FURNACE_MENU = MENU_TYPES.register("my_menu", () -> new MenuType<>(ProductionFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
