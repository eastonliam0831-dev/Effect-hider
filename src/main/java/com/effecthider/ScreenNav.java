package com.effecthider;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.lang.reflect.Method;

/**
 * Opens a screen. Minecraft moved setScreen around in recent versions
 * (Minecraft.setScreen vs Gui.setScreen), so this tries both without
 * needing to compile against either.
 */
final class ScreenNav {
    private ScreenNav() {
    }

    static void open(Screen screen) {
        Minecraft mc = Minecraft.getInstance();
        try {
            Method m = Minecraft.class.getMethod("setScreen", Screen.class);
            m.invoke(mc, screen);
            return;
        } catch (ReflectiveOperationException ignored) {
        }
        try {
            Object gui = Minecraft.class.getField("gui").get(mc);
            gui.getClass().getMethod("setScreen", Screen.class).invoke(gui, screen);
        } catch (ReflectiveOperationException ignored) {
        }
    }
}
