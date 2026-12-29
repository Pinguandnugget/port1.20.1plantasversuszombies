package com.zxkstudio.plantz.registry;

import com.zxkstudio.plantz.PlantzMod;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, PlantzMod.MODID);

    public static final RegistryObject<Item> SUN = ITEMS.register("sun",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PEASHOOTER_SPAWN_EGG = ITEMS.register("peashooter_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PEASHOOTER, 0x6BBF3A, 0x3E7D1F, new Item.Properties()));
    public static final RegistryObject<Item> SUNFLOWER_SPAWN_EGG = ITEMS.register("sunflower_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SUNFLOWER, 0xF2C230, 0x6B4A1A, new Item.Properties()));
    public static final RegistryObject<Item> WALLNUT_SPAWN_EGG = ITEMS.register("wallnut_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WALLNUT, 0xB07A3C, 0x6B4A1A, new Item.Properties()));
    public static final RegistryObject<Item> BROWNCOAT_SPAWN_EGG = ITEMS.register("browncoat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BROWNCOAT, 0x6C8B5A, 0x5A3A22, new Item.Properties()));

    public static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(SUN);
        }
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(PEASHOOTER_SPAWN_EGG);
            event.accept(SUNFLOWER_SPAWN_EGG);
            event.accept(WALLNUT_SPAWN_EGG);
            event.accept(BROWNCOAT_SPAWN_EGG);
        }
    }
}
