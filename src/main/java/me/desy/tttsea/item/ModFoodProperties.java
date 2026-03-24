package me.desy.tttsea.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;

public class ModFoodProperties {
    public static final FoodProperties PANCAKE = new FoodProperties.Builder().nutrition(6).saturationModifier(1f).build();

    public static final FoodProperties BATTER = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f)
            .effect(() -> new MobEffectInstance(MobEffects.POISON, 400), 1f).effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 400), 1f).usingConvertsTo(Items.BOWL).build();
}