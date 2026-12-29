package com.zxkstudio.plantz.registry;

import com.zxkstudio.plantz.PlantzMod;
import com.zxkstudio.plantz.entity.BrownCoat;
import com.zxkstudio.plantz.entity.CherryBomb;
import com.zxkstudio.plantz.entity.PotatoMine;
import com.zxkstudio.plantz.entity.Sun;
import com.zxkstudio.plantz.entity.PeaProjectile;
import com.zxkstudio.plantz.entity.PeaShooter;
import com.zxkstudio.plantz.entity.PlantEntity;
import com.zxkstudio.plantz.entity.Sunflower;
import com.zxkstudio.plantz.entity.WallNut;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, PlantzMod.MODID);

    public static final RegistryObject<EntityType<PeaShooter>> PEASHOOTER = ENTITIES.register("peashooter",
            () -> EntityType.Builder.of(PeaShooter::new, MobCategory.MISC)
                    .sized(0.6F, 0.9F).clientTrackingRange(8)
                    .build(PlantzMod.id("peashooter").toString()));

    public static final RegistryObject<EntityType<Sunflower>> SUNFLOWER = ENTITIES.register("sunflower",
            () -> EntityType.Builder.of(Sunflower::new, MobCategory.MISC)
                    .sized(0.6F, 1.2F).clientTrackingRange(8)
                    .build(PlantzMod.id("sunflower").toString()));

    public static final RegistryObject<EntityType<WallNut>> WALLNUT = ENTITIES.register("wallnut",
            () -> EntityType.Builder.of(WallNut::new, MobCategory.MISC)
                    .sized(0.7F, 1.0F).clientTrackingRange(8)
                    .build(PlantzMod.id("wallnut").toString()));

    public static final RegistryObject<EntityType<CherryBomb>> CHERRYBOMB = ENTITIES.register("cherrybomb",
            () -> EntityType.Builder.of(CherryBomb::new, MobCategory.MISC)
                    .sized(0.6F, 0.9F).clientTrackingRange(8)
                    .build(PlantzMod.id("cherrybomb").toString()));

    public static final RegistryObject<EntityType<PotatoMine>> POTATOMINE = ENTITIES.register("potatomine",
            () -> EntityType.Builder.of(PotatoMine::new, MobCategory.MISC)
                    .sized(0.6F, 0.5F).clientTrackingRange(8)
                    .build(PlantzMod.id("potatomine").toString()));

    public static final RegistryObject<EntityType<Sun>> SUN = ENTITIES.register("sun",
            () -> EntityType.Builder.<Sun>of(Sun::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(8).updateInterval(10).fireImmune()
                    .build(PlantzMod.id("sun").toString()));

    public static final RegistryObject<EntityType<BrownCoat>> BROWNCOAT = ENTITIES.register("browncoat",
            () -> EntityType.Builder.of(BrownCoat::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F).clientTrackingRange(8)
                    .build(PlantzMod.id("browncoat").toString()));

    public static final RegistryObject<EntityType<PeaProjectile>> PEA = ENTITIES.register("pea",
            () -> EntityType.Builder.<PeaProjectile>of(PeaProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10)
                    .build(PlantzMod.id("pea").toString()));

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(PEASHOOTER.get(), PlantEntity.createPlantAttributes(20.0D).build());
        event.put(SUNFLOWER.get(), PlantEntity.createPlantAttributes(20.0D).build());
        event.put(WALLNUT.get(), PlantEntity.createPlantAttributes(80.0D).build());
        event.put(CHERRYBOMB.get(), PlantEntity.createPlantAttributes(20.0D).build());
        event.put(POTATOMINE.get(), PlantEntity.createPlantAttributes(20.0D).build());
        event.put(BROWNCOAT.get(), Zombie.createAttributes().build());
    }
}
