package io.github.spidx_9226.advanced_copper_mod.block.entity;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.init.ModBlockEntities;
import io.github.spidx_9226.advanced_copper_mod.init.ModRecipeTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.BlastFurnaceMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.BlockState;

public class ProductionFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    public ProductionFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PRODUCTION_FURNACE_BLOCK_ENTITY.get(), pos, blockState, ModRecipeTypes.FUSION.get());
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable(AdvancedCopperMod.MOD_ID, "container.production_furnace");
    }

    @Override
    protected int getBurnDuration(FuelValues fuelValues, ItemStack itemStack) {
        return super.getBurnDuration(fuelValues, itemStack) / 2;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory player) {
        return new BlastFurnaceMenu(id, player, this, this.dataAccess);
    }
}
