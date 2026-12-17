package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.util.registry.ResourceRegistry;
import net.firemuffin303.thaidelight.ThaiDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public class ModSoundEvents {
    public static ResourceRegistry<SoundEvent> SOUND = ResourceRegistry.create(Registries.SOUND_EVENT,ThaiDelight.MOD_ID);

    public static Supplier<SoundEvent> MORTAR_CRAFT = SOUND.register("ui.mortar.take_result",() -> SoundEvent.createVariableRangeEvent(ThaiDelight.modid("ui.mortar.take_result")));
    public static Supplier<SoundEvent> SACK_CATCHING_DURIAN = SOUND.register("item.sack.catching_durian",() -> SoundEvent.createVariableRangeEvent(ThaiDelight.modid("item.sack.catching_durian")));

    public static void init(){
        SOUND.init();
    }

}
