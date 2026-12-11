package com.levelzguide.item;

import com.levelzguide.LevelZGuide;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class ModItems {
    private static final ResourceKey<Item> GUIDE_BOOK_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(LevelZGuide.MOD_ID, "guide_book"));

    public static final Item GUIDE_BOOK =
            new GuideBookItem(new Item.Properties().setId(GUIDE_BOOK_KEY).stacksTo(1));

    public static void register() {
        Registry.register(BuiltInRegistries.ITEM, GUIDE_BOOK_KEY, GUIDE_BOOK);
    }
}
