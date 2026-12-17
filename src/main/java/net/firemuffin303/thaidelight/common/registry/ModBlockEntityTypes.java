package net.firemuffin303.thaidelight.common.registry;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.block.blockentity.SackBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntityTypes {
    public static final BlockEntityType<SackBlockEntity> SACK_BLOCK_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ThaiDelight.modid("sack"),
            FabricBlockEntityTypeBuilder.create(SackBlockEntity::new, ModBlocks.SACK.get()).build());

    public static void init() {
    }
}
