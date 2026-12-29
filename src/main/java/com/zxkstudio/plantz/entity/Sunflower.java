package com.zxkstudio.plantz.entity;

import com.zxkstudio.plantz.registry.ModItems;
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
            this.spawnAtLocation(ModItems.SUN.get());
        }
    }
}
