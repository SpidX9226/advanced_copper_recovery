package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.block.CopperLeavesBlock;
import io.github.spidx_9226.advanced_copper_mod.block.ProductionFurnaceBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ACBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AdvancedCopperMod.MOD_ID);

    public static final DeferredBlock<CopperLeavesBlock> COPPER_LEAVES = BLOCKS.register(
            "copper_leaves",
            resourceLocation -> new CopperLeavesBlock(
                    BlockBehaviour.Properties.of().setId(
                            ResourceKey.create(Registries.BLOCK, resourceLocation)
                    ).destroyTime(2.0f).explosionResistance(10.0f).sound(SoundType.COPPER_GRATE).mapColor(MapColor.COLOR_ORANGE).noOcclusion()
            )
    );

    public static final DeferredBlock<ProductionFurnaceBlock> WAXED_PRODUCTION_FURNACE_BLOCK = BLOCKS.register(
            "waxed_production_furnace", registryName -> new ProductionFurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)
                    .requiresCorrectToolForDrops()
                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
    );

//    public static final DeferredBlock<WeatheredProductionFurnaceBlock> PRODUCTION_FURNACE_BLOCK = BLOCKS.register(
//            "production_furnace", registryName -> new WeatheredProductionFurnaceBlock(WeatheringCopper.WeatherState.UNAFFECTED, BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//    public static final DeferredBlock<WeatheredProductionFurnaceBlock> EXPOSED_PRODUCTION_FURNACE_BLOCK = BLOCKS.register(
//            "exposed_production_furnace", registryName -> new WeatheredProductionFurnaceBlock(WeatheringCopper.WeatherState.EXPOSED, BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//    public static final DeferredBlock<WeatheredProductionFurnaceBlock> WEATHERED_PRODUCTION_FURNACE_BLOCK = BLOCKS.register(
//            "weathered_production_furnace", registryName -> new WeatheredProductionFurnaceBlock(WeatheringCopper.WeatherState.WEATHERED, BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//    public static final DeferredBlock<WeatheredProductionFurnaceBlock> OXIDIZED_PRODUCTION_FURNACE_BLOCK = BLOCKS.register(
//            "oxidized_production_furnace", registryName -> new WeatheredProductionFurnaceBlock(WeatheringCopper.WeatherState.WEATHERED, BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//
//    public static final DeferredBlock<IronBarsBlock> WAXED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "waxed_copper_bars", resourceLocation -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, resourceLocation)))
//    );
//    public static final DeferredBlock<IronBarsBlock> WAXED_EXPOSED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "waxed_exposed_copper_bars", resourceLocation -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, resourceLocation)))
//    );
//    public static final DeferredBlock<IronBarsBlock> WAXED_WEATHERED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "waxed_weathered_copper_bars", resourceLocation -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, resourceLocation)))
//    );
//    public static final DeferredBlock<IronBarsBlock> WAXED_OXIDIZED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "waxed_oxidized_copper_bars", resourceLocation -> new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, resourceLocation)))
//    );

//    public static final DeferredBlock<CopperBarsBlock> COPPER_BARS_BLOCK = BLOCKS.register(
//            "copper_bars", registryName -> new CopperBarsBlock(WeatheringCopper.WeatherState.UNAFFECTED, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//    public static final DeferredBlock<CopperBarsBlock> EXPOSED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "exposed_copper_bars", registryName -> new CopperBarsBlock(WeatheringCopper.WeatherState.EXPOSED, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//    public static final DeferredBlock<CopperBarsBlock> WEATHERED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "weathered_copper_bars", registryName -> new CopperBarsBlock(WeatheringCopper.WeatherState.WEATHERED, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );
//    public static final DeferredBlock<CopperBarsBlock> OXIDIZED_COPPER_BARS_BLOCK = BLOCKS.register(
//            "oxidized_copper_bars", registryName -> new CopperBarsBlock(WeatheringCopper.WeatherState.OXIDIZED, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
//                    .requiresCorrectToolForDrops()
//                    .setId(ResourceKey.create(Registries.BLOCK, registryName)))
//    );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
