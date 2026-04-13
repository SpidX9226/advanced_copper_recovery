package io.github.spidx_9226.advanced_copper_mod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.util.ObfuscationReflectionHelper;
import net.minecraft.world.level.storage.ServerLevelData;


import static io.github.spidx_9226.advanced_copper_mod.AdvancedCopperMod.LOGGER;

public class TestItem extends Item {
    public TestItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        LOGGER.debug("Test item useOn()");

        Level level = context.getLevel();
        BlockPos blockPos = context.getClickedPos();
        Direction direction = context.getClickedFace();
        BlockState blockState = level.getBlockState(blockPos);

        if (level.isClientSide()) {
            LOGGER.debug("CLIENT: We in the client side!");

            if (blockState.is(Blocks.DIAMOND_BLOCK)) {
                LOGGER.debug("CLIENT: RESULT: SUCCESS");
                return InteractionResult.SUCCESS;
            } else {
                LOGGER.debug("CLIENT: RESULT: PASS");
                return InteractionResult.PASS;
            }
        }

        if (blockState.is(Blocks.DIAMOND_BLOCK)) {
            if (direction == Direction.UP) {
                LOGGER.debug("SERVER: Direction is UP");
                level.setBlock(blockPos, Blocks.GOLD_BLOCK.defaultBlockState(), 11);
            } else {
                LOGGER.debug("SERVER: Direction isn't UP");
                level.setBlock(blockPos, Blocks.IRON_BLOCK.defaultBlockState(), 11);
            }

            LOGGER.debug("SERVER: result SUCCESS");
            return InteractionResult.SUCCESS;
        }

        LOGGER.debug("SERVER: result PASS");
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Логика только на сервере (чтобы не было дублирования сообщений)
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            boolean isRainingNow = serverLevel.isRaining();

            int rainTicks;
            try {
                ServerLevelData serverLevelData = ObfuscationReflectionHelper.getPrivateValue(
                        ServerLevel.class, serverLevel, "serverLevelData"
                );
                rainTicks = serverLevelData.getRainTime();
            } catch (Exception e) {
                rainTicks = 0;
                player.displayClientMessage(Component.literal("§cОшибка чтения погоды!"), true);
            }

            String message;
            if (isRainingNow) {
                message = "§6Дождь идёт сейчас!";
            } else {
                // Переводим тики в минуты и секунды (20 тиков = 1 секунда)
                int totalSeconds = rainTicks / 20;
                int minutes = totalSeconds / 60;
                int seconds = totalSeconds % 60;

                if (minutes > 0) {
                    message = String.format("§bДо дождя: %d мин %d сек", minutes, seconds);
                } else {
                    message = String.format("§bДо дождя: %d сек", seconds);
                }
            }

            player.displayClientMessage(Component.literal(message), true);
        }

        // Возвращаем SUCCESS, чтобы анимация использования сработала
        return InteractionResult.SUCCESS;
    }
}