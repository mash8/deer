package mash.deer;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import mash.deer.register.EntityRegister;
import mash.deer.register.ItemRegister;
import mash.deer.register.SoundRegister;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import software.bernie.geckolib.GeckoLib;

@Mod(Config.MODID)
public class DeerMod {
    private static final Logger LOGGER = LogUtils.getLogger();

    public DeerMod() {
        GeckoLib.initialize();
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        EntityRegister.ENTITIES.register(bus);
        SoundRegister.SOUNDS.register(bus);
        ItemRegister.ITEMS.register(bus);
    }
}
