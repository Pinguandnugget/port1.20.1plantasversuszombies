package com.zxkstudio.plantz.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;

/** Plant that arms a fuse when a zombie comes close and then explodes (without hurting other plants). */
public abstract class ExplosivePlant extends PlantEntity {
    private static final EntityDataAccessor<Integer> SWELL_DIR =
            SynchedEntityData.defineId(ExplosivePlant.class, EntityDataSerializers.INT);

    private static final ExplosionDamageCalculator PLANT_SAFE = new ExplosionDamageCalculator() {
        @Override
        public boolean shouldDamageEntity(Explosion explosion, Entity entity) {
            return !(entity instanceof PlantEntity);
        }
    };

    private int swell;

    protected ExplosivePlant(EntityType<? extends ExplosivePlant> type, Level level) {
        super(type, level);
    }

    protected abstract int getMaxSwellTime();

    protected abstract double getTriggerRange();

    protected abstract float getExplosionRadius();

    protected boolean canTrigger() {
        return true;
    }

    /** Hook called right before the vanilla explosion; subclasses add extra damage / effects. */
    protected void onExplode() {
    }

    public int getSwellDir() {
        return this.entityData.get(SWELL_DIR);
    }

    public void setSwellDir(int dir) {
        this.entityData.set(SWELL_DIR, dir);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SWELL_DIR, -1);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide || !this.isAlive()) {
            return;
        }
        if (this.getSwellDir() <= 0 && this.canTrigger() && this.tickCount % 5 == 0) {
            double r = this.getTriggerRange();
            boolean zombieNear = !this.level().getEntitiesOfClass(Zombie.class, this.getBoundingBox().inflate(r, 1.0D, r), Entity::isAlive).isEmpty();
            if (zombieNear) {
                this.setSwellDir(1);
                this.triggerAnim(ACTION_CONTROLLER, ACTION_ANIM);
            }
        }
        if (this.getSwellDir() > 0 && ++this.swell >= this.getMaxSwellTime()) {
            this.explode();
        }
    }

    protected void explode() {
        this.setSwellDir(-1);
        this.onExplode();
        this.level().explode(this, null, PLANT_SAFE, this.getX(), this.getY(0.5D), this.getZ(),
                this.getExplosionRadius(), false, Level.ExplosionInteraction.NONE);
        this.discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Swell", this.swell);
        tag.putInt("SwellDir", this.getSwellDir());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.swell = tag.getInt("Swell");
        this.setSwellDir(tag.contains("SwellDir") ? tag.getInt("SwellDir") : -1);
    }
}
