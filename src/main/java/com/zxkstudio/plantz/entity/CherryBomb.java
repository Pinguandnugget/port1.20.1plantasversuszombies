package com.zxkstudio.plantz.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class CherryBomb extends ExplosivePlant {
    public CherryBomb(EntityType<? extends CherryBomb> type, Level level) {
        super(type, level);
    }

    @Override
    protected int getMaxSwellTime() {
        return 30;
    }

    @Override
    protected double getTriggerRange() {
        return 7.0D;
    }

    @Override
    protected float getExplosionRadius() {
        return 4.0F;
    }
}
