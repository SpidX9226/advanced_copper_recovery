package io.github.spidx_9226.advanced_copper_mod.init;

import io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod;
import io.github.spidx_9226.advanced_copper_mod.item.TestItem;
import io.github.spidx_9226.advanced_copper_mod.item.WaxedatorItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AdvancedCopperMod.MOD_ID);

    // INGOTS
    public static final DeferredItem<Item> EXPOSED_COPPER_INGOT = ITEMS.registerItem("exposed_copper_ingot", Item::new);
    public static final DeferredItem<Item> WEATHERED_COPPER_INGOT = ITEMS.registerItem("weathered_copper_ingot", Item::new);
    public static final DeferredItem<Item> OXIDIZED_COPPER_INGOT = ITEMS.registerItem("oxidized_copper_ingot", Item::new);

    public static final DeferredItem<BlockItem> COPPER_LEAVES = ITEMS.registerSimpleBlockItem(
            "copper_leaves",
            ModBlocks.COPPER_LEAVES, new Item.Properties()
    );

    public static final DeferredItem<WaxedatorItem> WAXEDATOR = ITEMS.registerItem(
            "waxedator", properties -> new WaxedatorItem(
                    new Item.Properties().durability(128).setId(ResourceKey.create(Registries.ITEM, properties.effectiveModel()))
            )
    );

    public static final DeferredItem<TestItem> TEST_ITEM = ITEMS.registerItem(
            "test_item", properties -> new TestItem(
                    new Item.Properties().durability(128).setId(ResourceKey.create(Registries.ITEM, properties.effectiveModel()))
            )
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
