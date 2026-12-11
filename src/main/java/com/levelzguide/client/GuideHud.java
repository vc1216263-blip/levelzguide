package com.levelzguide.client;

import com.levelzguide.LevelZGuide;
import com.levelzguide.config.ModConfig;
import com.levelzguide.util.LevelZHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class GuideHud {
    public static final Identifier HUD_ID = Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "level_hud");

    public static void register() {
        HudElementRegistry.addLast(HUD_ID, (graphics, tickCounter) -> {
            if (!ModConfig.get().enableHud) return;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return;
            if (mc.gui.screen() != null) return;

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
