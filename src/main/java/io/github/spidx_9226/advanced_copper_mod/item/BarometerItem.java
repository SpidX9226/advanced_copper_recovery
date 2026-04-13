package io.github.spidx_9226.advanced_copper_mod.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.fml.util.ObfuscationReflectionHelper;


public class BarometerItem extends Item {
    public BarometerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            boolean isRaining = serverLevel.isRaining();

            int rainTick;
            try {
                rainTick = ObfuscationReflectionHelper.getPrivateValue(
                        ServerLevel.class, serverLevel, "weatherTime"
                );
            } catch (NullPointerException e) {
                rainTick = 0;
                player.displayClientMessage(Component.literal("Error"), true);
            }
        }

        return InteractionResult.SUCCESS;
    }
}
