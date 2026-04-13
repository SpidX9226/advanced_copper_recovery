package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ACCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AdvancedCopperMod.MOD_ID);

    public static final Supplier<CreativeModeTab> ADVANCED_COPPER_TAB = CREATIVE_MODE_TABS.register(
            "advanced_copper_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + AdvancedCopperMod.MOD_ID + ".advanced_copper"))
                    .icon(() -> new ItemStack(Items.COPPER_INGOT))
                    .displayItems((params, output) -> {
                        output.accept(Items.COPPER_INGOT);
                        output.accept(ModItems.EXPOSED_COPPER_INGOT.get());
                        output.accept(ModItems.WEATHERED_COPPER_INGOT.get());
                        output.accept(ModItems.OXIDIZED_COPPER_INGOT.get());
                    }).build()
    );
}
