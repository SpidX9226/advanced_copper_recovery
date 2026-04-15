package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.gui.ProductionFurnaceMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ACMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, AdvancedCopperMod.MOD_ID);

    public static final Supplier<MenuType<ProductionFurnaceMenu>> PRODUCTION_FURNACE_MENU = MENU_TYPES.register(
            "production_furnace_menu", () ->
                    new MenuType<>(ProductionFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );
}
