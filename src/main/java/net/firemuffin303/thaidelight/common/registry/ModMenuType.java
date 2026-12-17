package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.menu.MortarMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class ModMenuType {
    public static final MenuType<MortarMenu> MORTAR = Registry.register(BuiltInRegistries.MENU, ThaiDelight.modid("mortar"),
            new MenuType<>(MortarMenu::new, FeatureFlags.VANILLA_SET));

    public static void init() {
    }
}
