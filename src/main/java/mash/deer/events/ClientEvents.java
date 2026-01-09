package mash.deer.events;

import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.common.Mod;
import mash.deer.Config;
import mash.deer.register.EntityRegister;
import mash.deer.renderer.DeerEntityRenderer;
import mash.deer.renderer.SlimeDeerEntityRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Config.MODID, bus = Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {
    // @SubscribeEvent
    // public static void
    // registerLayers(EntityRenderersEvent.RegisterLayerDefinitions e) {
    // e.registerLayerDefinition(DeerModel.LAYER_LOCATION,
    // DeerModel::createBodyLayer);
    // }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(EntityRegister.DEER_ENTITY.get(), DeerEntityRenderer::new);
        e.registerEntityRenderer(EntityRegister.SLIME_DEER_ENTITY.get(), SlimeDeerEntityRenderer::new);
    }

    // @SubscribeEvent
    // public static void onClientSetup(FMLClientSetupEvent event) {
    // EntityRenderers.register(NotDeer.DEER_ENTITY.get(), DeerEntityRenderer::new);
    // }
}
