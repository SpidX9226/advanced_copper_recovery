package io.github.spidx_9226.advanced_copper_mod.util;

import io.github.spidx_9226.advanced_copper_mod.init.ModMenuTypes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.item.crafting.RecipePropertySet;
import net.minecraft.world.item.crafting.RecipeType;

public class ProductionFurnaceMenu extends AbstractFurnaceMenu {
    public ProductionFurnaceMenu(int containerId, Inventory playerInventory) {
        super(ModMenuTypes.PRODUCTION_FURNACE_MENU.get(), RecipeType.BLASTING, RecipePropertySet.FURNACE_INPUT, RecipeBookType.FURNACE, containerId, playerInventory);
    }
}