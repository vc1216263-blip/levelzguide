package com.levelzguide.client;

import com.levelzguide.config.ModConfig;
import com.levelzguide.util.LevelZHelper;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

import java.util.Map;

public class TooltipHandler {
    public static void register() {
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            if (!ModConfig.get().enableTooltips) return;
            Player player = Minecraft.getInstance().player;
            if (player == null) return;

            Item item = stack.getItem();
            if (LevelZHelper.hasRequiredStackLevel(player, stack)) {
                return;
            }

            Map<Integer, Integer> reqs = LevelZHelper.getRequiredItemLevel(player, item);
            String reqText = LevelZHelper.formatRequirements(reqs);
            if (reqText.isEmpty()) {
                lines.add(Component.literal("Locked by LevelZ").withStyle(ChatFormatting.RED));
            } else {
                lines.add(Component.translatable("message.levelzguide.locked", reqText)
                        .withStyle(ChatFormatting.RED));
            }
        });
    }
}
