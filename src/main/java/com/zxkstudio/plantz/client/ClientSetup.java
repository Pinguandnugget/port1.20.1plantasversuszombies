package com.zxkstudio.plantz.client;

import com.zxkstudio.plantz.PlantzMod;
import com.zxkstudio.plantz.entity.BrownCoat;
import com.zxkstudio.plantz.entity.CherryBomb;
import com.zxkstudio.plantz.entity.PotatoMine;
import com.zxkstudio.plantz.entity.PeaProjectile;
import com.zxkstudio.plantz.entity.PeaShooter;
import com.zxkstudio.plantz.entity.Sunflower;
import com.zxkstudio.plantz.entity.WallNut;
import com.zxkstudio.plantz.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@Mod.EventBusSubscriber(modid = PlantzMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.PEASHOOTER.get(),
                ctx -> new GeoEntityRenderer<PeaShooter>(ctx, new PazModel<PeaShooter>("pea_shooter", "plant/peashooter/peashooter")));
        event.registerEntityRenderer(ModEntities.SUNFLOWER.get(),
                ctx -> new GeoEntityRenderer<Sunflower>(ctx, new PazModel<Sunflower>("sunflower", "plant/sunflower/sunflower")));
        event.registerEntityRenderer(ModEntities.WALLNUT.get(),
                ctx -> new GeoEntityRenderer<WallNut>(ctx, new PazModel<WallNut>("wall_nut", "plant/wallnut/wallnut")));
        event.registerEntityRenderer(ModEntities.CHERRYBOMB.get(),
                ctx -> new GeoEntityRenderer<CherryBomb>(ctx, new PazModel<CherryBomb>("cherry_bomb", "plant/cherrybomb/cherrybomb")));
        event.registerEntityRenderer(ModEntities.POTATOMINE.get(),
                ctx -> new GeoEntityRenderer<PotatoMine>(ctx, new PazModel<PotatoMine>("potato_mine", "plant/potatomine/potatomine")));
        event.registerEntityRenderer(ModEntities.SUN.get(), SunRenderer::new);
        event.registerEntityRenderer(ModEntities.BROWNCOAT.get(),
                ctx -> new GeoEntityRenderer<BrownCoat>(ctx, new PazModel<BrownCoat>("paz_zombie", "zombie/browncoat/browncoat")));
        event.registerEntityRenderer(ModEntities.PEA.get(),
                ctx -> new GeoEntityRenderer<PeaProjectile>(ctx, new PazModel<PeaProjectile>("pea", "projectile/pea")));
    }
}
