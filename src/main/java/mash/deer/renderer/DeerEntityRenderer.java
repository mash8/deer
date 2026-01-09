package mash.deer.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import mash.deer.Config;
import mash.deer.entity.deer.Deer;
import mash.deer.renderer.model.DeerGeoModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class DeerEntityRenderer extends GeoEntityRenderer<Deer> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Config.MODID,
            "textures/entity/deer.png");

    public DeerEntityRenderer(Context context) {
        super(context, new DeerGeoModel());
    }

    @Override
    public ResourceLocation getTextureLocation(Deer p_115812_) {
        return TEXTURE;
    }

    @Override
    public void render(Deer entity, float entityYaw, float partialTick, PoseStack poseStack,
            MultiBufferSource bufferSource, int packedLight) {
        if (entity.isBaby()) {
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}