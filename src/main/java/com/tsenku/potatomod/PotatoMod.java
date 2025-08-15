package com.tsenku.potatomod;

import com.tsenku.potatomod.entity.ModEntities;
import com.tsenku.potatomod.item.ModItemGroups;
import com.tsenku.potatomod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PotatoMod implements ModInitializer {
	public static final String MOD_ID = "potatomod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItemGroups.registerItemGroups();
        ModEntities.registerModEntities();
        ModItems.registerModItems();
	}
}