package com.zxkstudio.plantz.entity;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class Sunflower extends PlantEntity {
    private static final int SUN_INTERVAL_TICKS = 600;
    private int sunTimer = SUN_INTERVAL_TICKS;

    public Sunflower(EntityType<? extends Sunflower> type, Level level) {
        super(type, level);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide && this.isAlive() && --this.sunTimer <= 0) {
            this.sunTimer = SUN_INTERVAL_TICKS;
            this.triggerAnim(ACTION_CONTROLLER, ACTION_ANIM);
            Vec3 motion = new Vec3((this.random.nextDouble() - 0.5D) * 0.2D, 0.25D, (this.random.nextDouble() - 0.5D) * 0.2D);
            this.level().addFreshEntity(new Sun(this.level(), this.position().add(0.0D, this.getBbHeight(), 0.0D), motion, 1));
        }
    }
}
