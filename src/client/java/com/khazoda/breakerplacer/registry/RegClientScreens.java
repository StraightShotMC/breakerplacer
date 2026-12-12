package com.khazoda.breakerplacer.registry;

import com.khazoda.breakerplacer.screen.BreakerScreen;
import com.khazoda.breakerplacer.screen.PlacerScreen;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class RegClientScreens {
    public static void init() {
        var reg = (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN;
        MenuScreens.register(reg, RegScreenHandlers.PLACER_SCREEN_HANDLER, PlacerScreen::new);
        MenuScreens.register(reg, RegScreenHandlers.BREAKER_SCREEN_HANDLER, BreakerScreen::new);
    }
}
