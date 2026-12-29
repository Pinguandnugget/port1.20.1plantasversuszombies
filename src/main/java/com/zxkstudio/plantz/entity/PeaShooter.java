package com.zxkstudio.plantz.entity;

import com.zxkstudio.plantz.ai.ShootPeaGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class PeaShooter extends PlantEntity {
    public PeaShooter(EntityType<? extends PeaShooter> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ShootPeaGoal(this, 30));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Zombie.class, 5, true, false, e -> true));
    }
}
