package mash.deer;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Config.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    public static final String MODID = "deer";

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

}
