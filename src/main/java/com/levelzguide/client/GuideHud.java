package com.levelzguide.client;

import com.levelzguide.LevelZGuide;
import com.levelzguide.config.ModConfig;
import com.levelzguide.util.LevelZHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/**
 * HUD overlay. Drawing API for GuiGraphicsExtractor is still settling on 26.3;
 * registration is in place so we can fill in draw calls once the signature is stable.
 */
public class GuideHud {
    public static final Identifier HUD_ID = Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "level_hud");

    public static void register() {
        HudElementRegistry.addLast(HUD_ID, (graphics, tickCounter) -> {
            if (!ModConfig.get().enableHud) return;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return;
            if (mc.gui.screen() != null) return;
            // Touch LevelZ so the helper stays linked; text draw comes next patch
            LevelZHelper.getOverallLevel(mc.player);
        });
    }
}
