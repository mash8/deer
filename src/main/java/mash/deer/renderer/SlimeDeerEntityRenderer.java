package mash.deer.renderer;

import mash.deer.Config;
import mash.deer.entity.SlimeDeer.SlimeDeer;
import mash.deer.renderer.model.SlimeDeerGeoModel;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;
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
}
