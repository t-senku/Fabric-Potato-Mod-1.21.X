package com.tsenku.potatomod.entity;

import com.tsenku.potatomod.PotatoMod;
import com.tsenku.potatomod.entity.custom.ThrowablePotatoProjectileEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities{
    public static final EntityType<ThrowablePotatoProjectileEntity> THROWABLE_POTATO = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(PotatoMod.MOD_ID, "tomahawk"),
            EntityType.Builder.<ThrowablePotatoProjectileEntity>create(ThrowablePotatoProjectileEntity::new, SpawnGroup.MISC)
                    .dimensions(0.5f, 1.15f).build());


    public static void registerModEntities() {
        PotatoMod.LOGGER.info("Registering Mod Entities for " + PotatoMod.MOD_ID);
    }
}