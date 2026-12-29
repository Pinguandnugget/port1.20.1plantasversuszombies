package com.zxkstudio.plantz.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.zxkstudio.plantz.PlantzMod;
import com.zxkstudio.plantz.entity.Sun;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

/** Billboard sun sprite (16x16), scaled by value, blinking while about to expire. */
public class SunRenderer extends EntityRenderer<Sun> {
    private static final ResourceLocation TEXTURE = PlantzMod.id("textures/entity/sun.png");
    private static final int FULL_BRIGHT = 15728880;

    public SunRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(Sun sun) {
        return TEXTURE;
    }

    @Override
    protected int getBlockLightLevel(Sun sun, net.minecraft.core.BlockPos pos) {
        return 15;
    }

    @Override
    public void render(Sun sun, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int light) {
        if (sun.isExpiring() && sun.tickCount % 4 < 2) {
            return;
        }
        float scale = 0.5F + Math.min(sun.getValue(), 8) * 0.07F;
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.25D, 0.0D);
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
        poseStack.scale(scale, scale, scale);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        PoseStack.Pose pose = poseStack.last();
        Matrix4f matrix = pose.pose();
        Matrix3f normal = pose.normal();
        vertex(consumer, matrix, normal, -0.5F, -0.5F, 0.0F, 1.0F);
        vertex(consumer, matrix, normal, 0.5F, -0.5F, 1.0F, 1.0F);
        vertex(consumer, matrix, normal, 0.5F, 0.5F, 1.0F, 0.0F);
        vertex(consumer, matrix, normal, -0.5F, 0.5F, 0.0F, 0.0F);
        poseStack.popPose();
        super.render(sun, yaw, partialTick, poseStack, buffer, light);
    }

    private static void vertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal, float x, float y, float u, float v) {
        consumer.vertex(matrix, x, y, 0.0F).color(255, 255, 255, 255).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(FULL_BRIGHT).normal(normal, 0.0F, 1.0F, 0.0F).endVertex();
    }
}
