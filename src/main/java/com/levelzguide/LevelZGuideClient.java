package com.levelzguide;

import com.levelzguide.client.GuideHud;
import com.levelzguide.client.TooltipHandler;
import com.levelzguide.keybind.ModKeybinds;
import net.fabricmc.api.ClientModInitializer;

public class LevelZGuideClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModKeybinds.register();
        TooltipHandler.register();
        GuideHud.register();
    }
}
