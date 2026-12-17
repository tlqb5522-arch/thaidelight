package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.advancement.SackCatchTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModCriteriaTriggers {
    public static final SackCatchTrigger SACK_CATCH = Registry.register(BuiltInRegistries.TRIGGER_TYPES, ThaiDelight.modid("sack_catch"), new SackCatchTrigger());

    public static void init() {
    }
}
