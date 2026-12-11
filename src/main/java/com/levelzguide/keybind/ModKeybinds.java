package com.levelzguide.keybind;

import com.levelzguide.gui.GuideScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class ModKeybinds {
    public static KeyMapping OPEN_GUIDE;

    public static void register() {
        OPEN_GUIDE = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.levelzguide.open_guide",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                "category.levelzguide"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUIDE.consumeClick()) {
                if (client.player != null) {
                    Minecraft.getInstance().setScreen(new GuideScreen());
                }
            }
        });
    }
}
