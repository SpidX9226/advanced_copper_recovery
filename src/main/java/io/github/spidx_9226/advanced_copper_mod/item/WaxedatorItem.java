package io.github.spidx_9226.advanced_copper_mod.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.DataMapHooks;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod.LOGGER;

public class WaxedatorItem extends Item {
    public WaxedatorItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos blockPos = context.getClickedPos();
        BlockState blockState = level.getBlockState(blockPos);
        Player player = context.getPlayer();
        ItemStack itemStack = context.getItemInHand();

        Optional<BlockState> waxedBlock = getWaxedBlock(blockState);

        if (waxedBlock.isPresent()) {
            BlockState waxedState = waxedBlock.get();

            // for advancement
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, blockPos, itemStack);
            }

            int currentDamageValue = itemStack.getDamageValue() + 1;
            itemStack.setDamageValue(currentDamageValue);
            LOGGER.debug("Damage Value: {}", currentDamageValue);
            LOGGER.debug("Left durability: {}", 128 - currentDamageValue);

            level.setBlock(blockPos, waxedState, 11);

            level.gameEvent(GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Context.of(player, waxedState));
            level.levelEvent(player, 3003, blockPos, 0);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    public boolean isCombineRepairable(ItemStack stack) {
        return stack.is(Items.COPPER_INGOT);
    }

    private Optional<BlockState> getWaxedBlock(BlockState blockState) {
        return Optional.ofNullable(
                DataMapHooks.getBlockWaxed(blockState.getBlock())
        ).map(waxedBlock -> waxedBlock.withPropertiesOf(blockState));
    }
}
