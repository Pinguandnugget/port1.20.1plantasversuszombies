package com.zxkstudio.plantz.client;

import com.zxkstudio.plantz.PlantzMod;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;

/** Generic GeckoLib model: geo/{name}.geo.json, animations/{name}.animation.json, textures/entity/{texture}.png */
public class PazModel<T extends GeoAnimatable> extends GeoModel<T> {
    private final ResourceLocation model;
    private final ResourceLocation animation;
    private final ResourceLocation texture;

    public PazModel(String name, String texturePath) {
        this.model = PlantzMod.id("geo/" + name + ".geo.json");
        this.animation = PlantzMod.id("animations/" + name + ".animation.json");
        this.texture = PlantzMod.id("textures/entity/" + texturePath + ".png");
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return animation;
    }
}
