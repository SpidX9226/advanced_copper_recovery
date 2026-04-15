package io.github.spidx_9226.advanced_copper_mod.block;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.gui.ProductionFurnaceMenu;
import io.github.spidx_9226.advanced_copper_mod.init.ACBlockEntityTypes;
import io.github.spidx_9226.advanced_copper_mod.init.ACRecipeTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.*;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class ProductionFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    public ProductionFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(ACBlockEntityTypes.PRODUCTION_FURNACE_BLOCK_ENTITY.get(), pos, blockState, ACRecipeTypes.FUSION.get());
    }

    protected @NotNull Component getDefaultName() {
        return Component.translatable("container."+AdvancedCopperMod.MOD_ID+".production_furnace");
    }

    protected int getBurnDuration(@NotNull FuelValues fuelValues, @NotNull ItemStack itemStack) {
        return super.getBurnDuration(fuelValues, itemStack) / 2;
    }

    protected @NotNull AbstractContainerMenu createMenu(int id, @NotNull Inventory player) {
        return new ProductionFurnaceMenu(id, player, this, this.dataAccess);
    }
}
