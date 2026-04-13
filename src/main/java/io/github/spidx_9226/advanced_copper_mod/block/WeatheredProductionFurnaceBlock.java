package io.github.spidx_9226.advanced_copper_mod.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;

public class WeatheredProductionFurnaceBlock extends ProductionFurnaceBlock implements WeatheringCopper{
    public static final MapCodec<WeatheredProductionFurnaceBlock> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            WeatherState.CODEC.fieldOf("weathering_state").forGetter(WeatheredProductionFurnaceBlock::getAge),
                            propertiesCodec()
                    )
                    .apply(instance, WeatheredProductionFurnaceBlock::new)
    );

    private final WeatherState weatherState;

    @Override
    public MapCodec<WeatheredProductionFurnaceBlock> codec() {
        return CODEC;
    }

    public WeatheredProductionFurnaceBlock(WeatherState weatherState, Properties p_49773_) {
        super(p_49773_);
        this.weatherState = weatherState;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource randomSource) {
        this.changeOverTime(state, level, pos, randomSource);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    public WeatherState getAge() {
        return this.weatherState;
    }
}
