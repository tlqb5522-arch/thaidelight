package net.firemuffin303.thaidelight.util;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.firemuffin303.thaidelight.common.registry.ModAttachments;
import net.firemuffin303.thaidelight.network.ModLevelEventPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.registry.ModSounds;

import java.util.function.Supplier;

/** Bản gốc dùng @ExpectPlatform; bản Fabric 26.3 gọi thẳng Farmer's Delight / Fabric API. */
public class PlatformUtil {
    public static TagKey<Item> shearTag() {
        return ConventionalItemTags.SHEAR_TOOLS;
    }

    public static Block richSoilFarmBlock() {
        return ModBlocks.RICH_SOIL_FARMLAND.get();
    }

    public static Block farmerDelightRope() {
        return ModBlocks.ROPE.get();
    }

    public static boolean tomatoVineConfig() {
        return Configuration.ENABLE_TOMATO_VINE_CLIMBING_TAGGED_ROPES.get();
    }

    public static String defaultTomatoVineConfig() {
        return Configuration.DEFAULT_TOMATO_VINE_ROPE.get();
    }

    public static SoundEvent tomatoPickSound() {
        return ModSounds.BLOCK_TOMATOES_PICK_TOMATOES.get();
    }

    public static Supplier<Item> getTreeBarkItem() {
        return ModItems.TREE_BARK;
    }

    public static void addSpicyTime(int value, LivingEntity entity) {
        entity.setAttached(ModAttachments.SPICY, Math.max(0, entity.getAttachedOrElse(ModAttachments.SPICY, 0) + value));
    }

    public static int getSpicyTime(LivingEntity entity) {
        return entity.getAttachedOrElse(ModAttachments.SPICY, 0);
    }

    public static ModUtils.DurianComponentSupplier getDurianHeatComponent(LivingEntity entity) {
        return new ModUtils.DurianComponentSupplier(entity.getAttachedOrElse(ModAttachments.DURIAN_HEAT_TIME, 0),
                entity.getAttachedOrElse(ModAttachments.DURIAN_HEATED_UP, false));
    }

    public static void setDurianHeat(boolean value, LivingEntity entity) {
        entity.setAttached(ModAttachments.DURIAN_HEATED_UP, value);
    }

    public static void addDurianHeatTime(int value, LivingEntity entity) {
        entity.setAttached(ModAttachments.DURIAN_HEAT_TIME, Math.max(0, entity.getAttachedOrElse(ModAttachments.DURIAN_HEAT_TIME, 0) + value));
    }

    public static void playDurianCatchSound(ServerLevel serverLevel, Vec3 vec3, BlockPos blockPos) {
        for (ServerPlayer player : PlayerLookup.around(serverLevel, vec3, 32)) {
            ServerPlayNetworking.send(player, new ModLevelEventPacket((byte) 1, blockPos));
        }
    }
}
