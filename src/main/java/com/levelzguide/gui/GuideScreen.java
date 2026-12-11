package com.levelzguide.gui;

import com.levelzguide.util.LevelZHelper;
import net.levelz.level.LevelManager;
import net.levelz.level.Skill;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Simple skill overview screen for LevelZ.
 */
public class GuideScreen extends Screen {
    public GuideScreen() {
        super(Component.translatable("gui.levelzguide.title"));
    }

    @Override
    protected void init() {
        LinearLayout layout = LinearLayout.vertical().spacing(2);
        layout.defaultCellSetting().alignHorizontallyCenter();

        layout.addChild(new StringWidget(this.title, this.font));

        for (String line : buildLines()) {
            layout.addChild(new StringWidget(Component.literal(line), this.font));
        }

        layout.addChild(Button.builder(Component.translatable("gui.done"), b -> this.onClose())
                .width(100)
                .build());

        layout.visitWidgets(this::addRenderableWidget);
        layout.arrangeElements();
        layout.setPosition(this.width / 2 - layout.getWidth() / 2, 40);
    }

    private List<String> buildLines() {
        List<String> out = new ArrayList<>();
        Player player = this.minecraft != null ? this.minecraft.player : null;
        if (player == null) {
            out.add("No player");
            return out;
        }

        LevelManager lm = LevelZHelper.getManager(player);
        if (lm == null) {
            out.add("LevelZ not loaded");
            return out;
        }

        out.add("Overall Level: " + lm.getOverallLevel());
        out.add("Skill Points: " + lm.getSkillPoints());
        out.add(String.format("XP Progress: %.0f%%", lm.getLevelProgress() * 100f));
        out.add("");
        out.add("--- Skills ---");

        List<Skill> skills = new ArrayList<>(LevelManager.SKILLS.values());
        skills.sort(Comparator.comparingInt(Skill::getId));
        for (Skill skill : skills) {
            int level = lm.getSkillLevel(skill.getId());
            out.add(String.format("%s: %d / %d", skill.getKey(), level, skill.getMaxLevel()));
        }

        out.add("");
        out.add("Tip: Level skills to unlock gear.");
        out.add("Press K for the LevelZ skill screen.");
        return out;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
