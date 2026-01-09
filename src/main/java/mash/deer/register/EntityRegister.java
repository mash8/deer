package mash.deer.register;

import mash.deer.Config;
import mash.deer.entity.SlimeDeer.SlimeDeer;
import mash.deer.entity.deer.Deer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class EntityRegister {
        public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(
                        ForgeRegistries.ENTITY_TYPES,
                        Config.MODID);

        public static final RegistryObject<EntityType<Deer>> DEER_ENTITY = ENTITIES.register(Deer.ENTITY_NAME,
                        () -> EntityType.Builder.<Deer>of(Deer::new, MobCategory.CREATURE)
                                        .fireImmune()
                                        .sized(1.0f, 1.0f)
                                        .build(ResourceLocation.fromNamespaceAndPath(Config.MODID, Deer.ENTITY_NAME)
                                                        .toString()));

        public static final RegistryObject<EntityType<SlimeDeer>> SLIME_DEER_ENTITY = ENTITIES.register(
                        SlimeDeer.ENTITY_NAME,
                        () -> EntityType.Builder.<SlimeDeer>of(SlimeDeer::new, MobCategory.MONSTER)
                                        .fireImmune()
                                        .sized(1.0f, 1.0f)
                                        .build(ResourceLocation
                                                        .fromNamespaceAndPath(Config.MODID, SlimeDeer.ENTITY_NAME)
                                                        .toString()));

}
