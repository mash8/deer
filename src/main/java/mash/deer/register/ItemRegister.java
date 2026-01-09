package mash.deer.register;

import mash.deer.Config;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ItemRegister {
        public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
                        Config.MODID);

        public static final RegistryObject<Item> DEER_SPAWN_EGG = ITEMS.register("deer_spawn_egg",
                        () -> new ForgeSpawnEggItem(EntityRegister.DEER_ENTITY, 0x735540, 0xcaab94,
                                        new Item.Properties()));

        public static final RegistryObject<Item> SLIME_DEER_SPAWN_EGG = ITEMS.register("slime_deer_spawn_egg",
                        () -> new ForgeSpawnEggItem(EntityRegister.SLIME_DEER_ENTITY, 0x6aa84f, 0x735540,
                                        new Item.Properties()));

        public static final RegistryObject<Item> VENISON = ITEMS.register("venison",
                        () -> new Item(new Item.Properties().food(FoodRegister.VENISON)));

        public static final RegistryObject<Item> VENISON_COOKED = ITEMS.register("venison_cooked",
                        () -> new Item(new Item.Properties().food(FoodRegister.VENISON_COOKED)));
}
