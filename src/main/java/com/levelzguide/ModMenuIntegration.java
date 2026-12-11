package com.levelzguide;

import com.levelzguide.config.ModConfig;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.client.gui.screens.Screen;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return (Screen parent) -> {
            try {
                return AutoConfig.getConfigScreen(ModConfig.class, parent).get();
            } catch (Throwable t) {
                // Cloth Config API differences — fall back to parent
                return parent;
            }
        };
    }
}
