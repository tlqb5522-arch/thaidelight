package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;

// Đợt 1 chỉ có thuyền (thay OvenBoatVariant bằng thuyền vanilla, mỗi loại gỗ một EntityType). Cua, chuồn chuồn, trâu ở đợt 2.
public final class ModEntityTypes {
    private ModEntityTypes() {
    }

    public static final EntityType<Boat> DURIAN_BOAT = boat("durian_boat", () -> ModItems.DURIAN_BOAT.get());
    public static final EntityType<ChestBoat> DURIAN_CHEST_BOAT = chestBoat("durian_chest_boat", () -> ModItems.DURIAN_CHEST_BOAT.get());
    public static final EntityType<Boat> MANGO_BOAT = boat("mango_boat", () -> ModItems.MANGO_BOAT.get());
    public static final EntityType<ChestBoat> MANGO_CHEST_BOAT = chestBoat("mango_chest_boat", () -> ModItems.MANGO_CHEST_BOAT.get());
    public static final EntityType<Boat> COCONUT_BOAT = boat("coconut_boat", () -> ModItems.COCONUT_BOAT.get());
    public static final EntityType<ChestBoat> COCONUT_CHEST_BOAT = chestBoat("coconut_chest_boat", () -> ModItems.COCONUT_CHEST_BOAT.get());

    private static EntityType<Boat> boat(String name, java.util.function.Supplier<net.minecraft.world.item.Item> drop) {
        return register(name, EntityType.Builder.<Boat>of((type, level) -> new Boat(type, level, drop), MobCategory.MISC)
                .noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    }

    private static EntityType<ChestBoat> chestBoat(String name, java.util.function.Supplier<net.minecraft.world.item.Item> drop) {
        return register(name, EntityType.Builder.<ChestBoat>of((type, level) -> new ChestBoat(type, level, drop), MobCategory.MISC)
                .noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    }

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, ThaiDelight.modid(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void init() {
    }
}
