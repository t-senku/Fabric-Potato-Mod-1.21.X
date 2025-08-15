package com.tsenku.potatomod.item;

import com.tsenku.potatomod.PotatoMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    private static RegistryKey<ItemGroup> register() {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.ofVanilla("patata"));
    }

    public static final RegistryKey<ItemGroup> PATATA = register();

    public static final ItemGroup PATATAS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(PotatoMod.MOD_ID, "patata"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.THROWABLE_POTATO))
                    .displayName(Text.translatable("itemgroup.potatomod.patata"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.THROWABLE_POTATO);
                        entries.add(ModItems.THROWABLE_POISONOUS_POTATO);
                        entries.add(ModItems.POTATO_SOUP);
                    }).build());

    public static void registerItemGroups(){
        PotatoMod.LOGGER.info("Registering Item Groups for " + PotatoMod.MOD_ID);
    }
}
