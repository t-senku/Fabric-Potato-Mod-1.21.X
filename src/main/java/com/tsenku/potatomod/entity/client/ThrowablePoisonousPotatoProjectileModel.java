package com.tsenku.potatomod.entity.client;

import com.tsenku.potatomod.PotatoMod;
import com.tsenku.potatomod.entity.custom.ThrowablePotatoProjectileEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class ThrowablePoisonousPotatoProjectileModel extends EntityModel<ThrowablePotatoProjectileEntity> {
    public static final EntityModelLayer THROWABLE_POISONOUS_POTATO = new EntityModelLayer(Identifier.of(PotatoMod.MOD_ID, "throwable_poisonous_potato"), "main");
    private final ModelPart throwable_poisonous_potato;

    public ThrowablePoisonousPotatoProjectileModel(ModelPart root){
        this.throwable_poisonous_potato = root.getChild("throwable_poisonous_potato");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        @SuppressWarnings("unused")
        ModelPartData throwable_potato = modelPartData.addChild("throwable_poisonous_potato", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

        /*ModelPartData cube_r1 = throwable_potato.addChild("cube_r1", ModelPartBuilder.create().uv(24, 10).cuboid(4.0F, -1.0F, 2.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(24, 2).cuboid(0.0F, -1.0F, 3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(24, 0).cuboid(-2.0F, -1.0F, 2.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(18, 2).cuboid(-4.0F, -1.0F, 1.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(18, 0).cuboid(-5.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 24).cuboid(-1.0F, -1.0F, -4.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(12, 23).cuboid(-4.0F, -1.0F, -4.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(8, 23).cuboid(2.0F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(4, 23).cuboid(-5.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(20, 22).cuboid(3.0F, -1.0F, 3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 19).cuboid(1.0F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 17).cuboid(-1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 18).cuboid(1.0F, -1.0F, 3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 15).cuboid(3.0F, -1.0F, 1.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(16, 22).cuboid(4.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 15).cuboid(4.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 13).cuboid(2.0F, -1.0F, 2.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(12, 17).cuboid(-1.0F, -1.0F, 2.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 8).cuboid(-2.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 6).cuboid(-3.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(12, 14).cuboid(-4.0F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(14, 11).cuboid(-5.0F, -1.0F, -3.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(22, 4).cuboid(-3.0F, -1.0F, -4.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 22).cuboid(-2.0F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(12, 21).cuboid(2.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(6, 14).cuboid(3.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(8, 21).cuboid(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(10, 0).cuboid(0.0F, -1.0F, -2.0F, 3.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(4, 21).cuboid(-6.0F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(18, 20).cuboid(-2.0F, -1.0F, -4.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(20, 11).cuboid(3.0F, -1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 20).cuboid(4.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(14, 19).cuboid(1.0F, -1.0F, 2.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(6, 17).cuboid(0.0F, -1.0F, 1.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(8, 9).cuboid(-2.0F, -1.0F, 0.0F, 3.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-3.0F, -1.0F, -2.0F, 3.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(16, 9).cuboid(-1.0F, -1.0F, -3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(16, 7).cuboid(-4.0F, -1.0F, -3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 9).cuboid(1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(10, 19).cuboid(-5.0F, -1.0F, -4.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 12).cuboid(5.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(6, 19).cuboid(4.0F, -1.0F, -2.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(18, 18).cuboid(3.0F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(8, 5).cuboid(0.0F, -1.0F, -4.0F, 3.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(8, 3).cuboid(-4.0F, -1.0F, -5.0F, 4.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(8, 11).cuboid(5.0F, -1.0F, 0.9F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F))
                .uv(18, 16).cuboid(4.0F, -1.0F, 3.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 7).cuboid(0.0F, -1.0F, 4.0F, 4.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(16, 5).cuboid(-2.0F, -1.0F, 3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(10, 7).cuboid(-4.0F, -1.0F, 2.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(18, 14).cuboid(-5.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
                .uv(0, 3).cuboid(-6.0F, -1.0F, -2.0F, 1.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 1.0F, -1.5708F, 0.0F, 0.0F));
         */
        return TexturedModelData.of(modelData, 32, 32);
    }
    @Override
    public void setAngles(ThrowablePotatoProjectileEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        throwable_poisonous_potato.render(matrices, vertexConsumer, light, overlay, color);
    }
}
