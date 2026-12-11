package com.levelzguide.sound;

import com.levelzguide.LevelZGuide;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent LOCKED = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "locked"));
    public static final SoundEvent UNLOCKED = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "unlocked"));

    public static void register() {
        Registry.register(BuiltInRegistries.SOUND_EVENT,
                Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "locked"), LOCKED);
        Registry.register(BuiltInRegistries.SOUND_EVENT,
                Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "unlocked"), UNLOCKED);
    }
}
