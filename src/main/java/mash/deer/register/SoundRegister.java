package mash.deer.register;

import mash.deer.Config;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class SoundRegister {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS,
            Config.MODID);

    public static final RegistryObject<SoundEvent> DEER_AMBIENT = RegisterSound("deer_ambient");
    public static final RegistryObject<SoundEvent> DEER_HURT = RegisterSound("deer_hurt");

    private static RegistryObject<SoundEvent> RegisterSound(String name) {
        return SOUNDS.register(name,
                () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Config.MODID, name)));
    }
}
