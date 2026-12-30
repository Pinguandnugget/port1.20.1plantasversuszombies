package com.zxkstudio.plantz.entity;

import com.zxkstudio.plantz.registry.ModEntities;
import com.zxkstudio.plantz.registry.ModItems;
import com.zxkstudio.plantz.registry.ModSounds;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

/**
 * Collectable sun. Values from the original: lifetime 750 ticks, blinks during the last 40,
 * homes in on players within 8 blocks, merges with nearby suns (max value 64, award capped at 3 per pickup).
 */
public class Sun extends Entity {
    public static final int LIFETIME = 750;
    public static final int EXPIRING_TICKS = 40;
    public static final int MAX_VALUE = 64;
    public static final int MAX_AWARD_VALUE = 3;
    private static final double MAX_FOLLOW_DIST = 8.0D;
    private static final double MERGE_DISTANCE = 0.6D;
    private static final EntityDataAccessor<Integer> DATA_VALUE =
            SynchedEntityData.defineId(Sun.class, EntityDataSerializers.INT);

    public Sun(EntityType<? extends Sun> type, Level level) {
        super(type, level);
    }

    public Sun(Level level, Vec3 pos, Vec3 motion, int value) {
        this(ModEntities.SUN.get(), level);
        this.setPos(pos.x, pos.y, pos.z);
        this.setDeltaMovement(motion);
        this.setValue(value);
    }

    public int getValue() {
        return this.entityData.get(DATA_VALUE);
    }

    private void setValue(int value) {
        this.entityData.set(DATA_VALUE, Math.max(1, Math.min(MAX_VALUE, value)));
    }

    public boolean isExpiring() {
        return this.tickCount >= LIFETIME - EXPIRING_TICKS;
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_VALUE, 1);
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 motion = this.getDeltaMovement();

        Player nearest = this.level().getNearestPlayer(this, MAX_FOLLOW_DIST);
        if (nearest != null && !nearest.isSpectator()) {
            Vec3 to = nearest.getBoundingBox().getCenter().subtract(this.position());
            motion = motion.scale(0.85D).add(to.normalize().scale(0.06D));
        } else if (!this.onGround()) {
            motion = motion.add(0.0D, -0.02D, 0.0D);
        }
        this.move(MoverType.SELF, motion);
        double fx = this.onGround() ? 0.7D : 0.95D;
        this.setDeltaMovement(motion.x * fx, this.onGround() ? 0.0D : motion.y * 0.98D, motion.z * fx);

        if (this.level().isClientSide) {
            return;
        }
        if (this.tickCount >= LIFETIME) {
            this.discard();
            return;
        }
        if (this.tickCount % 5 == 0 && this.healPlants()) {
            return;
        }
        if (this.tickCount % 10 == 0) {
            this.mergeNearby();
        }
    }

    private boolean healPlants() {
        List<PlantEntity> plants = this.level().getEntitiesOfClass(PlantEntity.class, this.getBoundingBox().inflate(0.2D),
                p -> p.isAlive() && p.getHealth() < p.getMaxHealth());
        if (plants.isEmpty()) {
            return false;
        }
        plants.get(0).heal(this.getValue() * 2.0F);
        this.playPickupSound();
        this.discard();
        return true;
    }

    private void mergeNearby() {
        List<Sun> others = this.level().getEntitiesOfClass(Sun.class, this.getBoundingBox().inflate(MERGE_DISTANCE),
                s -> s != this && s.isAlive() && s.getId() > this.getId());
        for (Sun other : others) {
            if (this.getValue() + other.getValue() <= MAX_VALUE) {
                this.setValue(this.getValue() + other.getValue());
                this.tickCount = Math.min(this.tickCount, other.tickCount);
                other.discard();
            }
        }
    }

    @Override
    public void playerTouch(Player player) {
        if (this.level().isClientSide || !this.isAlive()) {
            return;
        }
        ItemStack stack = new ItemStack(ModItems.SUN.get(), Math.min(this.getValue(), MAX_AWARD_VALUE));
        player.getInventory().add(stack);
        if (!stack.isEmpty()) {
            player.drop(stack, false);
        }
        this.playPickupSound();
        this.discard();
    }

    private void playPickupSound() {
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.SUN_PICKUP.get(), SoundSource.NEUTRAL, 0.6F, 1.0F);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.tickCount = tag.getInt("Age");
        this.setValue(Math.max(1, tag.getInt("Value")));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Age", this.tickCount);
        tag.putInt("Value", this.getValue());
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}
