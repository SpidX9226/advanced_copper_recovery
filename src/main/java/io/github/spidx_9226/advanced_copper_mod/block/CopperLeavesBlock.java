package io.github.spidx_9226.advanced_copper_mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class CopperLeavesBlock extends Block {
    public CopperLeavesBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (random.nextDouble() < 0.07) {
            ParticleUtils.spawnParticleBelow(level, pos, random, ParticleTypes.ELECTRIC_SPARK);
        }
    }
}
