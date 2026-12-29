package com.zxkstudio.plantz.ai;

import com.zxkstudio.plantz.entity.PeaProjectile;
import com.zxkstudio.plantz.entity.PlantEntity;
import java.util.EnumSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Fires a PeaProjectile at the current target every {@code intervalTicks}. */
public class ShootPeaGoal extends Goal {
    private final PlantEntity plant;
    private final int intervalTicks;
    private int cooldown;

    public ShootPeaGoal(PlantEntity plant, int intervalTicks) {
        this.plant = plant;
        this.intervalTicks = intervalTicks;
        this.setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.plant.getTarget();
        return target != null && target.isAlive();
    }

    @Override
    public void start() {
        this.cooldown = 10;
    }

    @Override
    public void tick() {
        LivingEntity target = this.plant.getTarget();
        if (target == null) {
            return;
        }
        this.plant.getLookControl().setLookAt(target, 30.0F, 30.0F);
        if (--this.cooldown <= 0 && this.plant.hasLineOfSight(target)) {
            this.cooldown = this.intervalTicks;
            this.plant.triggerAnim(PlantEntity.ACTION_CONTROLLER, PlantEntity.ACTION_ANIM);
            PeaProjectile pea = new PeaProjectile(this.plant.level(), this.plant);
            Vec3 dir = target.getEyePosition().subtract(this.plant.getEyePosition()).normalize();
            pea.setPos(this.plant.getX() + dir.x * 0.6D, this.plant.getEyeY() - 0.1D, this.plant.getZ() + dir.z * 0.6D);
            pea.shoot(dir.x, dir.y, dir.z, 1.2F, 0.5F);
            this.plant.level().addFreshEntity(pea);
        }
    }
}
