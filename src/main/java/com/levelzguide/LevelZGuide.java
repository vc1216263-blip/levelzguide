package com.levelzguide;

import com.levelzguide.config.ModConfig;
import com.levelzguide.event.LockEvents;
import com.levelzguide.item.ModItems;
import com.levelzguide.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LevelZGuide implements ModInitializer {
    public static final String MOD_ID = "levelzguide";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModConfig.init();
        ModItems.register();
        ModSounds.register();
        LockEvents.register();
        LOGGER.info("LevelZ Guide loaded!");
    }
}
