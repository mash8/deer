package mash.deer.events;

import mash.deer.Config;
import mash.deer.entity.SlimeDeer.SlimeDeer;
import mash.deer.entity.deer.Deer;
import mash.deer.register.EntityRegister;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraft.world.level.levelgen.Heightmap;

@Mod.EventBusSubscriber(modid = Config.MODID, bus = Bus.MOD)
public final class ServerModEvents {
    @SubscribeEvent
    public static void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityRegister.DEER_ENTITY.get(), Deer.createAttributes().build());
        event.put(EntityRegister.SLIME_DEER_ENTITY.get(), SlimeDeer.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        event.register(EntityRegister.DEER_ENTITY.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.WORLD_SURFACE,
                Deer::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(EntityRegister.SLIME_DEER_ENTITY.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.WORLD_SURFACE,
                SlimeDeer::canSpawn, SpawnPlacementRegisterEvent.Operation.OR);
    }
}
