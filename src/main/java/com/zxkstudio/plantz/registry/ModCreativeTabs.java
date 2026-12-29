package com.zxkstudio.plantz.registry;

import com.zxkstudio.plantz.PlantzMod;
import com.zxkstudio.plantz.item.SeedPacketItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PlantzMod.MODID);

    public static final String[] PLANTS = {"peashooter", "sunflower", "wallnut", "cherrybomb", "potatomine"};

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.plantz.main"))
                    .icon(() -> SeedPacketItem.of(PlantzMod.id("peashooter")))
                    .displayItems((params, output) -> {
                        for (String plant : PLANTS) {
                            output.accept(SeedPacketItem.of(PlantzMod.id(plant)));
                        }
                        output.accept(ModItems.SUN.get());
                        output.accept(ModItems.SUN_BOTTLE.get());
                        output.accept(ModItems.PEASHOOTER_SPAWN_EGG.get());
                        output.accept(ModItems.SUNFLOWER_SPAWN_EGG.get());
                        output.accept(ModItems.WALLNUT_SPAWN_EGG.get());
                        output.accept(ModItems.CHERRYBOMB_SPAWN_EGG.get());
                        output.accept(ModItems.POTATOMINE_SPAWN_EGG.get());
                        output.accept(ModItems.BROWNCOAT_SPAWN_EGG.get());
                    })
                    .build());
}
