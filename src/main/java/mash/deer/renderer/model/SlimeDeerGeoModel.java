package mash.deer.renderer.model;

import mash.deer.Config;
import mash.deer.entity.SlimeDeer.SlimeDeer;
import mash.deer.entity.deer.Deer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class SlimeDeerGeoModel extends GeoModel<SlimeDeer> {

    private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(Config.MODID,
            "geo/slime_deer.geo.json");
    private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(Config.MODID,
            "textures/entity/slime_deer.png");
    private final ResourceLocation animations = ResourceLocation.fromNamespaceAndPath(Config.MODID,
            "animations/slime_deer.animation.json");

    @Override
    public ResourceLocation getModelResource(SlimeDeer animatable) {
        return this.model;
    }

    @Override
    public ResourceLocation getTextureResource(SlimeDeer animatable) {
        return this.texture;
    }

    @Override
    public ResourceLocation getAnimationResource(SlimeDeer animatable) {
        return this.animations;
    }

    @Override
    public void setCustomAnimations(SlimeDeer animatable, long instanceId, AnimationState<SlimeDeer> animationState) {
        CoreGeoBone head = getAnimationProcessor().getBone("skull");

        if (head != null) {
            EntityModelData entityData = (EntityModelData) animationState.getData(DataTickets.ENTITY_MODEL_DATA);

            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}
