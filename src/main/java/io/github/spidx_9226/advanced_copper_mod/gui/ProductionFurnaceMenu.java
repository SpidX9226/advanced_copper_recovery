package io.github.spidx_9226.advanced_copper_mod.gui;

import io.github.spidx_9226.advanced_copper_mod.init.ACMenuTypes;
import io.github.spidx_9226.advanced_copper_mod.init.ACRecipeTypes;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.item.crafting.RecipePropertySet;

public class ProductionFurnaceMenu extends AbstractFurnaceMenu {
    public ProductionFurnaceMenu(int containerId, Inventory playerInventory) {
        super(ACMenuTypes.PRODUCTION_FURNACE_MENU.get(), ACRecipeTypes.FUSION.get(), RecipePropertySet.FURNACE_INPUT, RecipeBookType.BLAST_FURNACE, containerId, playerInventory);
    }

    public ProductionFurnaceMenu(int containerId, Inventory playerInventory, Container blastFurnaceContainer, ContainerData blastFurnaceData) {
        super(ACMenuTypes.PRODUCTION_FURNACE_MENU.get(), ACRecipeTypes.FUSION.get(), RecipePropertySet.FURNACE_INPUT, RecipeBookType.BLAST_FURNACE, containerId, playerInventory, blastFurnaceContainer, blastFurnaceData);
    }
}
