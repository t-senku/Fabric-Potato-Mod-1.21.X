package com.tsenku.potatomod.item;

import com.tsenku.potatomod.PotatoMod;
import com.tsenku.potatomod.item.custom.ThrowablePotatoItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item THROWABLE_POTATO = registerItem("throwable_potato",
            new ThrowablePotatoItem(new Item.Settings()));
    public static final Item POTATO_SOUP = registerItem("potato_soup",
            new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(PotatoMod.MOD_ID, name), item);
    }

    public static void registerModItems(String name, Item item){
        PotatoMod.LOGGER.info("Registering Moditems for " + PotatoMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(THROWABLE_POTATO);
            entries.add(POTATO_SOUP);
        });
    }
}
