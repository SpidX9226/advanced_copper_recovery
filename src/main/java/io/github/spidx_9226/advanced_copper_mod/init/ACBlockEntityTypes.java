package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.block.ProductionFurnaceBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ACBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, AdvancedCopperMod.MOD_ID);

    public static final Supplier<BlockEntityType<ProductionFurnaceBlockEntity>> PRODUCTION_FURNACE_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register(
                    "production_furnace_block_entity",
                    () -> new BlockEntityType<>(
                            ProductionFurnaceBlockEntity::new,
                            false,
                            ACBlocks.WAXED_PRODUCTION_FURNACE_BLOCK.get()   
                    )
            );
}
