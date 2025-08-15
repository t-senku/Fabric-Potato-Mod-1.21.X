package com.tsenku.potatomod;

import com.tsenku.potatomod.entity.ModEntities;
import com.tsenku.potatomod.entity.client.ThrowablePoisonousPotatoProjectileModel;
import com.tsenku.potatomod.entity.client.ThrowablePotatoProjectileModel;
import com.tsenku.potatomod.entity.client.ThrowablePotatoProjectileRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class PotatoModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(ThrowablePotatoProjectileModel.THROWABLE_POTATO,
                ThrowablePotatoProjectileModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.THROWABLE_POTATO, ThrowablePotatoProjectileRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(ThrowablePoisonousPotatoProjectileModel.THROWABLE_POISONOUS_POTATO,
                ThrowablePotatoProjectileModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.THROWABLE_POISONOUS_POTATO, ThrowablePotatoProjectileRenderer::new);
    }
}
