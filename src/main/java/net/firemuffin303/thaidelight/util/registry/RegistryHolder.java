package net.firemuffin303.thaidelight.util.registry;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

/** Thay cho RegistryHolder của Muffin's Oven API: giữ giá trị đã đăng ký ngay lập tức. */
public final class RegistryHolder<T> implements Supplier<T> {
    private final ResourceKey<T> key;
    private final Holder.Reference<T> holder;

    RegistryHolder(ResourceKey<T> key, Holder.Reference<T> holder) {
        this.key = key;
        this.holder = holder;
    }

    @Override
    public T get() {
        return holder.value();
    }

    public ResourceKey<T> key() {
        return key;
    }

    public Holder<T> holder() {
        return holder;
    }
}
