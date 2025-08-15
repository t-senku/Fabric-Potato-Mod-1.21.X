package com.tsenku.potatomod.entity.custom;

import com.tsenku.potatomod.entity.ModEntities;
import com.tsenku.potatomod.item.ModItems;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class ThrowablePoisonousPotatoProjectileEntity extends PersistentProjectileEntity {
    @SuppressWarnings("FieldMayBeFinal")
    float rotation = 0;
    public Vector2f groundedOffset;

    public ThrowablePoisonousPotatoProjectileEntity(EntityType<? extends PersistentProjectileEntity> entityType, World world) {
        super(entityType, world);
    }

    public ThrowablePoisonousPotatoProjectileEntity(World world, PlayerEntity player){
        super(ModEntities.THROWABLE_POISONOUS_POTATO, player, world, new ItemStack(ModItems.THROWABLE_POISONOUS_POTATO), null);
        this.setPosition(
                player.getX(),
                player.getEyeY() - 0.1,
                player.getZ()
        );
        this.setRotation(player.getYaw(), player.getPitch());
    }

    @Override
    protected ItemStack getDefaultItemStack() {
        return null;
    }

    public float getRenderingRotation(){
        /*rotation += 0.5f;
        if(rotation >= 360){
            rotation = 0;
        }*/
        return rotation;
    }

    public boolean isGrounded() {return inGround;}

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult){
        super.onEntityHit(entityHitResult);
        Entity entity = entityHitResult.getEntity();
        entity.damage(this.getDamageSources().thrown(this, this.getOwner()), 4);

        if(!this.getWorld().isClient()){
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }

    @Override
    protected void onBlockHit(BlockHitResult result){
        super.onBlockHit(result);

        if(result.getSide() == Direction.SOUTH) groundedOffset = new Vector2f(215f, 180f);
        if(result.getSide() == Direction.SOUTH) groundedOffset = new Vector2f(215f, 0f);
        if(result.getSide() == Direction.EAST)  groundedOffset = new Vector2f(215f, -90f);
        if(result.getSide() == Direction.WEST)  groundedOffset = new Vector2f(215f, 90f);
        if(result.getSide() == Direction.UP)    groundedOffset = new Vector2f(115f, 180f);
        if(result.getSide() == Direction.DOWN)  groundedOffset = new Vector2f(285f, 180f);
    }
}
