package com.zxkstudio.plantz.registry;

import com.zxkstudio.plantz.PlantzMod;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, PlantzMod.MODID);

    public static final RegistryObject<SoundEvent> PLANT_EXPLODE = register("entity.plant_explode");
    public static final RegistryObject<SoundEvent> POTATOMINE_EXPLODE = register("entity.potatomine.explode");
    public static final RegistryObject<SoundEvent> SUN_PICKUP = register("entity.sun.pickup");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(PlantzMod.id(name)));
    }
}
