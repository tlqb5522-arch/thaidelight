package net.firemuffin303.thaidelight.common.registry;

import com.mojang.serialization.MapCodec;
import java.util.List;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.block.cauldron.FermentedFishCauldronBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;

// Máy phân phát bỏ Cá tuyết / Cá hồi / Cá nhiệt đới vào Vạc nước đầy thì thành vạc mắm cá, không thì nhả cá ra như thường
// (danh sách hành vi ở data/muffins_thaidelight/dispense_behavior/salt_fish.json).
public final class ModDispenserBehavior implements DispenseBehavior {
    public static final MapCodec<ModDispenserBehavior> CODEC = MapCodec.unit(new ModDispenserBehavior());

    private ModDispenserBehavior() {
    }

    public static void init() {
        Identifier id = ThaiDelight.modid("salt_fish");
        Registry.register(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, id, CODEC);
        ResourceKey<List<DispenseBehavior>> key = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, id);
        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(List.of(Items.COD, Items.SALMON, Items.TROPICAL_FISH),
                (builder, lookup, item) -> builder.set(DataComponents.DISPENSE_BEHAVIOR, lookup.getOrThrow(key))));
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        BlockState state = source.level().getBlockState(pos);
        if (!state.is(Blocks.WATER_CAULDRON) || state.getValue(LayeredCauldronBlock.LEVEL) != LayeredCauldronBlock.MAX_FILL_LEVEL) {
            return DispenseResult.failure();
        }
        source.level().setBlockAndUpdate(pos, ModBlocks.FERMENTED_FISH_CAULDRON.get().defaultBlockState().setValue(FermentedFishCauldronBlock.LEVEL, 3));
        stack.shrink(1);
        return DispenseResult.success(stack);
    }

    @Override
    public MapCodec<ModDispenserBehavior> codec() {
        return CODEC;
    }
}
