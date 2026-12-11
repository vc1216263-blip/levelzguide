package com.levelzguide.keybind;

import com.levelzguide.LevelZGuide;
import com.levelzguide.gui.GuideScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class ModKeybinds {
    public static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "main"));

    public static KeyMapping OPEN_GUIDE;

    public static void register() {
        OPEN_GUIDE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.levelzguide.open_guide",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_G,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUIDE.consumeClick()) {
                if (client.player != null) {
                    Minecraft.getInstance().gui.setScreen(new GuideScreen());
                }
            }
        });
    }
}
