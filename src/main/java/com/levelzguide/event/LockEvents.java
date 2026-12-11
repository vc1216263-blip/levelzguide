package com.levelzguide.event;

import com.levelzguide.config.ModConfig;
import com.levelzguide.sound.ModSounds;
import com.levelzguide.util.LevelZHelper;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;

import java.util.Map;

public class LockEvents {
    public static void register() {
        PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
            if (!ModConfig.get().enableLockedAnnouncements) return true;
            if (world.isClientSide()) return true;

            Block block = state.getBlock();
            if (LevelZHelper.hasRequiredMiningLevel(player, block)) {
                return true;
            }

            Map<Integer, Integer> reqs = LevelZHelper.getRequiredMiningLevel(player, block);
            String reqText = LevelZHelper.formatRequirements(reqs);
            player.displayClientMessage(
                    Component.translatable("message.levelzguide.locked_block", reqText.isEmpty() ? "?" : reqText),
                    true
            );

            if (ModConfig.get().enableSounds && player instanceof ServerPlayer serverPlayer) {
                world.playSound(null, pos, ModSounds.LOCKED, SoundSource.PLAYERS, 0.6f, 0.8f);
            }
            return false;
        });
    }
}
