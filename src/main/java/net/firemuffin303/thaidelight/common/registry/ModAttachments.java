package net.firemuffin303.thaidelight.common.registry;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.firemuffin303.thaidelight.ThaiDelight;

/** Thay Cardinal Components (spicy, durian_heat) bằng attachment của Fabric API. */
public class ModAttachments {
    public static final AttachmentType<Integer> SPICY = AttachmentRegistry.create(ThaiDelight.modid("spicy"),
            builder -> builder.persistent(Codec.INT).copyOnDeath());
    public static final AttachmentType<Integer> DURIAN_HEAT_TIME = AttachmentRegistry.create(ThaiDelight.modid("durian_heat_time"),
            builder -> builder.persistent(Codec.INT));
    public static final AttachmentType<Boolean> DURIAN_HEATED_UP = AttachmentRegistry.create(ThaiDelight.modid("durian_heated_up"),
            builder -> builder.persistent(Codec.BOOL));

    public static void init() {
    }
}
