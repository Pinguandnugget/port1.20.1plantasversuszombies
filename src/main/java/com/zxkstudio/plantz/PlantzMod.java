package com.zxkstudio.plantz;

import com.zxkstudio.plantz.registry.ModCreativeTabs;
import com.zxkstudio.plantz.registry.ModEntities;
import com.zxkstudio.plantz.registry.ModItems;
import com.zxkstudio.plantz.registry.ModSounds;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(PlantzMod.MODID)
public class PlantzMod {
    public static final String MODID = "plantz";

    public PlantzMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        bus.addListener(ModEntities::registerAttributes);
        ModSounds.SOUNDS.register(bus);
        ModCreativeTabs.TABS.register(bus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }
}
