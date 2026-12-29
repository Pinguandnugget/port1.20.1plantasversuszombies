package com.zxkstudio.plantz.registry;

import com.zxkstudio.plantz.PlantzMod;
import com.zxkstudio.plantz.item.SeedPacketItem;
import com.zxkstudio.plantz.item.SunItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, PlantzMod.MODID);

    public static final RegistryObject<Item> SUN = ITEMS.register("sun",
            () -> new SunItem(new Item.Properties()));
    public static final RegistryObject<Item> SUN_BOTTLE = ITEMS.register("sun_bottle",
            () -> new Item(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> SEED_PACKET = ITEMS.register("seed_packet",
            () -> new SeedPacketItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> PEASHOOTER_SPAWN_EGG = ITEMS.register("peashooter_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PEASHOOTER, 0x6BBF3A, 0x3E7D1F, new Item.Properties()));
    public static final RegistryObject<Item> SUNFLOWER_SPAWN_EGG = ITEMS.register("sunflower_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SUNFLOWER, 0xF2C230, 0x6B4A1A, new Item.Properties()));
    public static final RegistryObject<Item> WALLNUT_SPAWN_EGG = ITEMS.register("wallnut_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WALLNUT, 0xB07A3C, 0x6B4A1A, new Item.Properties()));
    public static final RegistryObject<Item> CHERRYBOMB_SPAWN_EGG = ITEMS.register("cherrybomb_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CHERRYBOMB, 0xC8202B, 0x2E7D32, new Item.Properties()));
    public static final RegistryObject<Item> POTATOMINE_SPAWN_EGG = ITEMS.register("potatomine_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.POTATOMINE, 0xC9A66B, 0x8B1A1A, new Item.Properties()));
    public static final RegistryObject<Item> BROWNCOAT_SPAWN_EGG = ITEMS.register("browncoat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BROWNCOAT, 0x6C8B5A, 0x5A3A22, new Item.Properties()));
}
