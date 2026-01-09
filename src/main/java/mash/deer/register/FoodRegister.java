package mash.deer.register;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public final class FoodRegister {
    public static final FoodProperties VENISON = new FoodProperties.Builder()
            .meat()
            .nutrition(3)
            .saturationMod(0.3f)
            .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 200, 0), 1f)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200, 0), 1f)
            .build();

    public static final FoodProperties VENISON_COOKED = new FoodProperties.Builder()
            .meat()
            .nutrition(8)
            .saturationMod(0.8f)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 50, 0), 1f)
            .build();
}
