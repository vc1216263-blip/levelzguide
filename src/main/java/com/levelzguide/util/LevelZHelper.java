package com.levelzguide.util;

import net.levelz.access.LevelManagerAccess;
import net.levelz.level.LevelManager;
import net.levelz.level.Skill;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.Map;

/**
 * Thin wrapper around LevelZ's LevelManager API (2.x / 26.3).
 */
public final class LevelZHelper {
    private LevelZHelper() {}

    public static LevelManager getManager(Player player) {
        if (player instanceof LevelManagerAccess access) {
            return access.getLevelManager();
        }
        return null;
    }

    public static int getOverallLevel(Player player) {
        LevelManager lm = getManager(player);
        return lm != null ? lm.getOverallLevel() : 0;
    }

    public static int getSkillPoints(Player player) {
        LevelManager lm = getManager(player);
        return lm != null ? lm.getSkillPoints() : 0;
    }

    public static int getSkillLevel(Player player, int skillId) {
        LevelManager lm = getManager(player);
        return lm != null ? lm.getSkillLevel(skillId) : 0;
    }

    public static int getSkillLevel(Player player, String skillKey) {
        LevelManager lm = getManager(player);
        if (lm == null) return 0;
        for (Skill skill : LevelManager.SKILLS.values()) {
            if (skill.getKey().equalsIgnoreCase(skillKey)) {
                return lm.getSkillLevel(skill.getId());
            }
        }
        return 0;
    }

    public static boolean hasRequiredMiningLevel(Player player, Block block) {
        LevelManager lm = getManager(player);
        if (lm == null) return true;
        return lm.hasRequiredMiningLevel(block);
    }

    public static Map<Integer, Integer> getRequiredMiningLevel(Player player, Block block) {
        LevelManager lm = getManager(player);
        if (lm == null) return Map.of();
        return lm.getRequiredMiningLevel(block);
    }

    public static boolean hasRequiredItemLevel(Player player, Item item) {
        LevelManager lm = getManager(player);
        if (lm == null) return true;
        return lm.hasRequiredItemLevel(item);
    }

    public static boolean hasRequiredStackLevel(Player player, ItemStack stack) {
        LevelManager lm = getManager(player);
        if (lm == null) return true;
        return lm.hasRequiredStackLevel(stack);
    }

    public static Map<Integer, Integer> getRequiredItemLevel(Player player, Item item) {
        LevelManager lm = getManager(player);
        if (lm == null) return Map.of();
        return lm.getRequiredItemLevel(item);
    }

    public static String skillName(int skillId) {
        Skill skill = LevelManager.SKILLS.get(skillId);
        return skill != null ? skill.getKey() : ("skill#" + skillId);
    }

    public static String formatRequirements(Map<Integer, Integer> reqs) {
        if (reqs == null || reqs.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer, Integer> e : reqs.entrySet()) {
            if (e.getValue() <= 0) continue;
            if (!sb.isEmpty()) sb.append(", ");
            sb.append(skillName(e.getKey())).append(" ").append(e.getValue());
        }
        return sb.toString();
    }
}
