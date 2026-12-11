package com.levelzguide.gui;

import com.levelzguide.util.LevelZHelper;
import net.levelz.level.LevelManager;
import net.levelz.level.Skill;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Simple in-game guide that lists the player's LevelZ skills and overall progress.
 */
public class GuideScreen extends Screen {
    private static final int PANEL_WIDTH = 240;
    private static final int LINE_HEIGHT = 12;

    private List<String> lines = List.of();

    public GuideScreen() {
        super(Component.translatable("gui.levelzguide.title"));
    }

    @Override
    protected void init() {
        rebuildLines();
        int bottom = this.height / 2 + 90;
        this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> this.onClose())
                .bounds(this.width / 2 - 50, bottom, 100, 20)
                .build());
    }

    private void rebuildLines() {
        List<String> out = new ArrayList<>();
        Player player = this.minecraft != null ? this.minecraft.player : null;
        if (player == null) {
            out.add("No player");
            this.lines = out;
            return;
        }

        LevelManager lm = LevelZHelper.getManager(player);
        if (lm == null) {
            out.add("LevelZ not loaded");
            this.lines = out;
            return;
        }

        out.add("Overall Level: " + lm.getOverallLevel());
        out.add("Skill Points: " + lm.getSkillPoints());
        out.add("XP Progress: " + String.format("%.0f%%", lm.getLevelProgress() * 100f));
        out.add("");
        out.add("--- Skills ---");

        List<Skill> skills = new ArrayList<>(LevelManager.SKILLS.values());
        skills.sort(Comparator.comparingInt(Skill::getId));
        for (Skill skill : skills) {
            int level = lm.getSkillLevel(skill.getId());
            out.add(String.format("%s: %d / %d", skill.getKey(), level, skill.getMaxLevel()));
        }

        out.add("");
        out.add("Tip: Level skills to unlock gear,");
        out.add("blocks, crafting and more.");
        out.add("Press K for the LevelZ skill screen.");
        this.lines = out;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);

        int panelX = this.width / 2 - PANEL_WIDTH / 2;
        int panelY = this.height / 2 - 100;
        graphics.fill(panelX - 4, panelY - 4, panelX + PANEL_WIDTH + 4, panelY + 180, 0xC0101010);
        graphics.fill(panelX - 2, panelY - 2, panelX + PANEL_WIDTH + 2, panelY + 178, 0xC0303030);

        graphics.drawCenteredString(this.font, this.title, this.width / 2, panelY + 4, 0xFFFFFF);

        int y = panelY + 20;
        for (String line : lines) {
            graphics.drawString(this.font, line, panelX + 8, y, 0xE0E0E0, false);
            y += LINE_HEIGHT;
            if (y > panelY + 160) break;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
