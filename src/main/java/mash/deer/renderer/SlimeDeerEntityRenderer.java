package mash.deer.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import mash.deer.Config;
import mash.deer.entity.SlimeDeer.SlimeDeer;
import mash.deer.renderer.model.SlimeDeerGeoModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;

public class SlimeDeerEntityRenderer extends GeoEntityRenderer<SlimeDeer> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Config.MODID,
            "textures/entity/slime_deer.png");

    public SlimeDeerEntityRenderer(Context context) {
        super(context, new SlimeDeerGeoModel());
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(SlimeDeer slimeDeer) {
        return TEXTURE;
    }

    @Override
    public void render(SlimeDeer slimeDeer, float entityYaw, float partialTick, PoseStack poseStack,
            MultiBufferSource bufferSource, int packedLight) {
        poseStack.scale(0.999f, 0.999f, 0.999f);
        poseStack.translate(0f, 0.001f, 0f);

        float slimeDeerSize = (float) slimeDeer.getSize();
        float slimeDeerSquish = Mth.lerp(slimeDeer.getScale(), slimeDeer.oSquish, slimeDeer.squish)
                / (slimeDeerSize * 0.5F + 1.0F);
        ;
        float somethingSquishRelated = 1.0f / (slimeDeerSquish + 1.0f);
        float scale = slimeDeerSize * somethingSquishRelated;
        poseStack.scale(scale, 1.0F / somethingSquishRelated * slimeDeerSize, scale);

        this.shadowRadius = 0.25F * (float) slimeDeer.getSize();

        super.render(slimeDeer, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
