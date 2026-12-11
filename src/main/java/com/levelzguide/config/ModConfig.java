package com.levelzguide.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;

@Config(name = "levelzguide")
public class ModConfig implements ConfigData {
    public boolean enableLockedAnnouncements = true;
    public boolean enableSounds = true;
    public boolean enableTooltips = true;
    public boolean enableHud = true;
    public boolean showSkillLevelsOnHud = true;

    public static void init() {
        AutoConfig.register(ModConfig.class, GsonConfigSerializer::new);
    }

    public static ModConfig get() {
        return AutoConfig.getConfigHolder(ModConfig.class).getConfig();
    }
}
