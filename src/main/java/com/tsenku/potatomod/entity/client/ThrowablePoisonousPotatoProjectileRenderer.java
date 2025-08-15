package com.tsenku.potatomod.entity.client;

import com.tsenku.potatomod.PotatoMod;
import com.tsenku.potatomod.entity.custom.ThrowablePoisonousPotatoProjectileEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class ThrowablePoisonousPotatoProjectileRenderer extends EntityRenderer<ThrowablePoisonousPotatoProjectileEntity> {
    private static final Identifier TEXTURE = Identifier.of(PotatoMod.MOD_ID, "texture/entity/potatomod/throwable_poisonous_potato");
    protected ThrowablePoisonousPotatoProjectileModel model;

    public ThrowablePoisonousPotatoProjectileRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        this.model = new ThrowablePoisonousPotatoProjectileModel(ctx.getPart(ThrowablePoisonousPotatoProjectileModel.THROWABLE_POISONOUS_POTATO));
    }

    public void render(ThrowablePoisonousPotatoProjectileEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light){
        matrices.push();

        MinecraftClient.getInstance().getItemRenderer().renderItem(
                new ItemStack(Items.POISONOUS_POTATO), // or your custom item if retextured
                ModelTransformationMode.GROUND, // or FIXED/other as desired
                light,
                OverlayTexture.DEFAULT_UV,
                matrices,
                vertexConsumers,
                entity.getWorld(),
                0 // seed
        );
        if(!entity.isGrounded()){
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(MathHelper.lerp(tickDelta, 0, entity.getYaw())));
            //matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(MathHelper.lerp(tickDelta, entity.prevPitch, entity.getPitch())));
            matrices.translate(0, -1f, 0);
        }
        else{
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(entity.groundedOffset.getY()));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.groundedOffset.getX()));
            matrices.translate(0, -1f, 0);
        }
        VertexConsumer vertexConsumer = ItemRenderer.getDirectItemGlintConsumer(vertexConsumers, this.model.getLayer(TEXTURE), false, false);
        this.model.render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(ThrowablePoisonousPotatoProjectileEntity entity) {
        return TEXTURE;
    }
}
