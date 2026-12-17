package net.firemuffin303.thaidelight.util.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

/**
 * Thay cho ResourceRegistry của Muffin's Oven API. Đăng ký ngay khi gọi register.
 * Từ 1.21.2, Block/Item cần biết khóa của mình khi tạo Properties: trong lúc gọi supplier,
 * {@link #blockProps()}, {@link #copy(BlockBehaviour)} và {@link #itemProps()} gắn sẵn khóa đang đăng ký.
 */
public final class ResourceRegistry<T> {
    private static ResourceKey<Block> currentBlock;
    private static ResourceKey<Item> currentItem;

    private final ResourceKey<? extends Registry<T>> registryKey;
    private final String namespace;

    private ResourceRegistry(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        this.registryKey = registryKey;
        this.namespace = namespace;
    }

    public static <T> ResourceRegistry<T> create(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
        return new ResourceRegistry<>(registryKey, namespace);
    }

    @SuppressWarnings("unchecked")
    public <V extends T> RegistryHolder<V> register(String id, Supplier<V> supplier) {
        ResourceKey<T> key = ResourceKey.create(registryKey, Identifier.fromNamespaceAndPath(namespace, id));
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(registryKey.identifier());
        V value;
        if (registryKey.equals(Registries.BLOCK)) {
            ResourceKey<Block> prev = currentBlock;
            currentBlock = (ResourceKey<Block>) (Object) key;
            try { value = supplier.get(); } finally { currentBlock = prev; }
        } else if (registryKey.equals(Registries.ITEM)) {
            ResourceKey<Item> prev = currentItem;
            currentItem = (ResourceKey<Item>) (Object) key;
            try { value = supplier.get(); } finally { currentItem = prev; }
        } else {
            value = supplier.get();
        }
        return (RegistryHolder<V>) (Object) new RegistryHolder<>(key, Registry.registerForHolder(registry, key, value));
    }

    @SuppressWarnings("unchecked")
    public Holder<T> registerHolder(String id, Supplier<? extends T> supplier) {
        RegistryHolder<T> holder = register(id, () -> (T) supplier.get());
        return holder.holder();
    }

    public void init() {
        // Đăng ký đã xảy ra khi lớp được nạp; giữ hàm cho khớp mã gốc.
    }

    private static ResourceKey<Block> blockKey() {
        if (currentBlock == null) throw new IllegalStateException("Tạo Properties khối ngoài lúc đăng ký");
        return currentBlock;
    }

    public static BlockBehaviour.Properties blockProps() {
        return BlockBehaviour.Properties.of().setId(blockKey());
    }

    public static BlockBehaviour.Properties copy(BlockBehaviour block) {
        return BlockBehaviour.Properties.ofFullCopy(block).setId(blockKey());
    }

    /** Khối tường (bảng gỗ, hoa tường) rơi ra và mang tên theo khối gốc. */
    public static BlockBehaviour.Properties dropLike(Supplier<Block> block) {
        return blockProps().overrideLootTable(block.get().getLootTable()).overrideDescription(block.get().getDescriptionId());
    }

    public static Item.Properties itemProps() {
        if (currentItem == null) throw new IllegalStateException("Tạo Item.Properties ngoài lúc đăng ký");
        return new Item.Properties().setId(currentItem);
    }
}
