package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.world.feature.stateproviders.RandomHorizontalFacingStateProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import com.mojang.serialization.MapCodec;

public class ModBlockStateProviderTypes {
    public static final MapCodec<RandomHorizontalFacingStateProvider> RANDOM_HORIZONTAL_FACING = Registry.register(BuiltInRegistries.BLOCK_STATE_PROVIDER_TYPE,
            ThaiDelight.modid("random_horizontal_facing"), RandomHorizontalFacingStateProvider.CODEC);

    public static void init() {
    }
}
