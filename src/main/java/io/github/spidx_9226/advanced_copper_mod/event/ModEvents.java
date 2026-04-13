package io.github.spidx_9226.advanced_copper_mod.event;

import io.github.spidx_9226.advanced_copper_mod.util.ModMaps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "advanced_copper_mod")
public class ModEvents {
    @SubscribeEvent
    public static void onTickInventoryEvent(PlayerTickEvent.Pre event) {
        Player player = event.getEntity();
        Level level = player.level();
        Inventory inventory = player.getInventory();
        if (!level.isClientSide() && (double)player.getRandom().nextFloat() < 0.3) {
            for(int i = 0; i < inventory.getContainerSize(); ++i) {
                float second_chance = player.getRandom().nextFloat();
                ItemStack itemStack = inventory.getItem(i);
                if (ModMaps.OXIDATION_MAP.containsKey(itemStack.getItem()) && second_chance < 5.2E-4F) {
                    int count = itemStack.getCount();
                    int currentDamage = inventory.getItem(i).getDamageValue();
                    inventory.setItem(i, new ItemStack(ModMaps.getOxidized(itemStack.getItem()), count));
                    if (currentDamage > 0) {
                        inventory.getItem(i).setDamageValue(currentDamage);
                    }
                }
            }
        }

    }

    @SubscribeEvent
    public static void onTickEvent(EntityTickEvent.Pre event) {
        Entity entity = event.getEntity();
        Level level = entity.level();
        if (!level.isClientSide() && entity instanceof ItemEntity itemEntity) {
            ItemStack itemStack = itemEntity.getItem();
            BlockPos pos = itemEntity.blockPosition();
            BlockState state = level.getBlockState(pos);
            if (state.is(Blocks.WATER_CAULDRON) && ModMaps.OXIDATION_MAP_FOR_CAULDRON.containsKey(itemStack.getItem()) && itemEntity.getAge() > 20) {
                int waterLevel = (Integer)state.getValue(LayeredCauldronBlock.LEVEL);
                if (waterLevel > 0) {
                    if (waterLevel == 1) {
                        level.setBlockAndUpdate(pos, Blocks.CAULDRON.defaultBlockState());
                    } else {
                        level.setBlockAndUpdate(pos, (BlockState)state.setValue(LayeredCauldronBlock.LEVEL, waterLevel - 1));
                    }

                    if (level instanceof ServerLevel) {
                        ServerLevel serverLevel = (ServerLevel)level;
                        serverLevel.sendParticles(ParticleTypes.BUBBLE, (double)pos.getX() + (double)0.5F, (double)pos.getY() + 0.8, (double)pos.getZ() + (double)0.5F, 10, 0.3, 0.2, 0.3, 0.05);
                        serverLevel.sendParticles(ParticleTypes.SMOKE, (double)pos.getX() + (double)0.5F, (double)pos.getY() + 0.8, (double)pos.getZ() + (double)0.5F, 5, 0.1, 0.1, 0.1, 0.01);
                    }

                    int currentDamage = itemEntity.getItem().getDamageValue();
                    ItemStack newItemStack = new ItemStack((ItemLike)ModMaps.OXIDATION_MAP_FOR_CAULDRON.get(itemStack.getItem()), itemStack.getCount());
                    newItemStack.setDamageValue(currentDamage);
                    ItemEntity newEntity = new ItemEntity(level, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(), newItemStack);
                    itemEntity.discard();
                    level.addFreshEntity(newEntity);
                    level.playSound((Entity)null, pos, SoundEvents.COPPER_HIT, SoundSource.BLOCKS, 1.0F, 1.0F);
                    level.gameEvent((Entity)null, GameEvent.ITEM_INTERACT_FINISH, pos);
                }
            }
        }

    }

    @SubscribeEvent
    public static void onRightClickEvent(UseItemOnBlockEvent event) {
        Level level = event.getLevel();
        if (!level.isClientSide()) {
            ItemStack itemStack = event.getItemStack();
            BlockPos pos = event.getPos();
            BlockState blockState = event.getLevel().getBlockState(pos);
            if (blockState.is(Blocks.WATER_CAULDRON) && ModMaps.OXIDATION_MAP.containsKey(itemStack.getItem())) {
                int waterLevel = (Integer)blockState.getValue(LayeredCauldronBlock.LEVEL);
                if (waterLevel == 1) {
                    level.setBlockAndUpdate(pos, Blocks.CAULDRON.defaultBlockState());
                } else {
                    level.setBlockAndUpdate(pos, (BlockState)blockState.setValue(LayeredCauldronBlock.LEVEL, waterLevel - 1));
                }

                if (level instanceof ServerLevel) {
                    ServerLevel serverLevel = (ServerLevel)level;
                    serverLevel.sendParticles(ParticleTypes.BUBBLE, (double)pos.getX() + (double)0.5F, (double)pos.getY() + 0.8, (double)pos.getZ() + (double)0.5F, 10, 0.3, 0.2, 0.3, 0.05);
                    serverLevel.sendParticles(ParticleTypes.SMOKE, (double)pos.getX() + (double)0.5F, (double)pos.getY() + 0.8, (double)pos.getZ() + (double)0.5F, 5, 0.1, 0.1, 0.1, 0.01);
                }

                int currentDamage = itemStack.getDamageValue();
                ItemStack newItemStack = new ItemStack((ItemLike)ModMaps.OXIDATION_MAP.get(itemStack.getItem()));
                if (!event.getPlayer().getAbilities().instabuild) {
                    newItemStack.setDamageValue(currentDamage);
                    event.getItemStack().shrink(1);
                }

                if (!event.getPlayer().addItem(newItemStack)) {
                    event.getPlayer().drop(newItemStack, false);
                }

                Player var9 = event.getPlayer();
                if (var9 instanceof ServerPlayer) {
                    ServerPlayer serverPlayer = (ServerPlayer)var9;
                    serverPlayer.containerMenu.broadcastChanges();
                }

                level.playSound((Entity)null, pos, SoundEvents.COPPER_HIT, SoundSource.BLOCKS, 1.0F, 1.0F);
                level.gameEvent((Entity)null, GameEvent.ITEM_INTERACT_FINISH, pos);
                event.setCanceled(true);
            }
        }

    }
}
