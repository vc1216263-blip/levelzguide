package com.levelzguide.client;

import com.levelzguide.config.ModConfig;
import com.levelzguide.util.LevelZHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;

public class GuideHud {
    public static void register() {
        HudRenderCallback.EVENT.register((graphics, tickDelta) -> {
            if (!ModConfig.get().enableHud) return;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.options.hideGui) return;
            if (mc.screen != null) return;

            Player player = mc.player;
            int overall = LevelZHelper.getOverallLevel(player);
            int points = LevelZHelper.getSkillPoints(player);

            Font font = mc.font;
            int x = 6;
            int y = 6;
            graphics.drawString(font, "LevelZ: Lv " + overall, x, y, 0xA0E0FF, true);
            if (ModConfig.get().showSkillLevelsOnHud && points > 0) {
                graphics.drawString(font, "Points: " + points, x, y + 10, 0x80FF80, true);
            }
        });
    }
}
