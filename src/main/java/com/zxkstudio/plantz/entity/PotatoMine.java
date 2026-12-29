package com.zxkstudio.plantz.entity;

import com.zxkstudio.plantz.registry.ModSounds;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.core.animation.RawAnimation;

/** Buried until armed; explodes (radius 1, 4-tick fuse) when a zombie steps on it. */
public class PotatoMine extends ExplosivePlant {
    public static final int ARM_TICKS = 300; // provisional: the original's arming time was not recovered
    private static final float DIRECT_DAMAGE = 100.0F; // provisional: one-shots regular zombies like in PvZ
    private static final RawAnimation HIDE = RawAnimation.begin().thenLoop("hide");
    private static final EntityDataAccessor<Boolean> ARMED =
            SynchedEntityData.defineId(PotatoMine.class, EntityDataSerializers.BOOLEAN);
    private int armTimer = ARM_TICKS;

    public PotatoMine(EntityType<? extends PotatoMine> type, Level level) {
        super(type, level);
    }

    public boolean isArmed() {
        return this.entityData.get(ARMED);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ARMED, false);
    }

    @Override
    protected RawAnimation mainAnimation() {
        return this.isArmed() ? super.mainAnimation() : HIDE;
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && !this.isArmed() && --this.armTimer <= 0) {
            this.entityData.set(ARMED, true);
            this.triggerAnim(ACTION_CONTROLLER, "warmup");
        }
        super.tick();
    }

    @Override
    protected boolean canTrigger() {
        return this.isArmed();
    }

    @Override
    protected int getMaxSwellTime() {
        return 4;
    }

    @Override
    protected double getTriggerRange() {
        return 1.0D;
    }

    @Override
    protected float getExplosionRadius() {
        return 1.0F;
    }

    @Override
    protected void onExplode() {
        List<Zombie> victims = this.level().getEntitiesOfClass(Zombie.class, this.getBoundingBox().inflate(1.5D), LivingEntity::isAlive);
        for (Zombie z : victims) {
            z.hurt(this.damageSources().explosion(this, this), DIRECT_DAMAGE);
        }
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.POTATOMINE_EXPLODE.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ArmTimer", this.armTimer);
        tag.putBoolean("Armed", this.isArmed());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.armTimer = tag.contains("ArmTimer") ? tag.getInt("ArmTimer") : ARM_TICKS;
        this.entityData.set(ARMED, tag.getBoolean("Armed"));
    }
}
