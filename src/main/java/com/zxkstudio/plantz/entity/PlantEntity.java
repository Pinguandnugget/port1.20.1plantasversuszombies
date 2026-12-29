package com.zxkstudio.plantz.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

/** Base class for all plants: rooted in place, persistent, animated with GeckoLib. */
public abstract class PlantEntity extends PathfinderMob implements GeoEntity {
    public static final String ACTION_CONTROLLER = "action";
    public static final String ACTION_ANIM = "action";
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("idle");
    private static final RawAnimation ACTION = RawAnimation.begin().thenPlay("action");
    private static final RawAnimation WARMUP = RawAnimation.begin().thenPlay("warmup");

    /** True only while a plant explosion is being resolved, so plants are not hurt by their own blasts. */
    public static boolean plantExplosionActive = false;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected PlantEntity(EntityType<? extends PlantEntity> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createPlantAttributes(double health) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    protected RawAnimation mainAnimation() {
        return IDLE;
    }

    @Override
    public boolean ignoreExplosion() {
        return plantExplosionActive;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(Entity entity) {
    }

    @Override
    public void knockback(double strength, double x, double z) {
    }

    @Override
    public boolean removeWhenFarAway(double distanceSqr) {
        return false;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", 0, state -> state.setAndContinue(this.mainAnimation())));
        controllers.add(new AnimationController<>(this, ACTION_CONTROLLER, 0, state -> PlayState.STOP)
                .triggerableAnim(ACTION_ANIM, ACTION)
                .triggerableAnim("warmup", WARMUP));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
