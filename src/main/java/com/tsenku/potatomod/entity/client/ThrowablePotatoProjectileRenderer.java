package com.tsenku.potatomod.entity.client;

import com.tsenku.potatomod.PotatoMod;
import com.tsenku.potatomod.entity.custom.ThrowablePotatoProjectileEntity;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class ThrowablePotatoProjectileRenderer extends EntityRenderer<ThrowablePotatoProjectileEntity> {
    private static final Identifier TEXTURE = Identifier.of(PotatoMod.MOD_ID, "textures/entity/throwable_potato/throwable_potato.png");
    protected ThrowablePotatoProjectileModel model;

    public ThrowablePotatoProjectileRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        this.model = new ThrowablePotatoProjectileModel(ctx.getPart(ThrowablePotatoProjectileModel.THROWABLE_POTATO));
    }

    public void render(ThrowablePotatoProjectileEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light){
        matrices.push();

        if(!entity.isGrounded()){
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(MathHelper.lerp(tickDelta, entity.prevYaw, entity.getYaw())));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.getRenderingRotation()*5f));
            matrices.translate(0, -1f, 0);
        }
        else{
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(entity.groundedOffset.getY()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.groundedOffset.getX()));
            matrices.translate(0, -1f, 0);
        }

        VertexConsumer vertexConsumer = ItemRenderer.getDirectItemGlintConsumer(vertexConsumers, this.model.getLayer(TEXTURE), false, false);
    }

    @Override
    public Identifier getTexture(ThrowablePotatoProjectileEntity entity) {
        return TEXTURE;
    }
}
