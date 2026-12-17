package net.firemuffin303.thaidelight.common.registry;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * Từ 1.21.2 giá trị dinh dưỡng (FoodProperties) và cách ăn/hiệu ứng (Consumable) tách làm hai thành phần.
 * Mỗi món giữ cả hai trong {@link Food}.
 */
public class ModFoods {
    public static final Food LIME = food(4, 0.2F).build();
    public static final Food LIME_SLICE = food(2, 0.1F).fast().build();
    public static final Food PEPPER = food(2, 0.1F).fast().alwaysEdible().build();
    public static final Food DURIAN_PULP = food(8, 0.4F).build();
    public static final Food COCONUT_MEAT = food(2, 0.2F).build();
    public static final Food MANGO = food(6, 0.4F).build();
    public static final Food MANGO_SLICE = food(3, 0.2F).build();
    public static final Food PAPAYA = food(5, 0.4F).build();
    public static final Food SLICED_PAPAYA = food(3, 0.2F).build();
    public static final Food RAW_PAPAYA = food(4, 0.2F).build();
    public static final Food SLICED_UNRIPE_PAPAYA = food(1, 0.1F).fast().alwaysEdible().build();
    public static final Food CRAB = food(2, 0.1F).build();
    public static final Food COOKED_CRAB = food(8, 0.5F).build();
    public static final Food DRAGONFLY = food(2, 0.1F).alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.HUNGER,10*20,0), 0.8F)
            .effect(new MobEffectInstance(MobEffects.NAUSEA,10*20,0), 0.8F).build();
    public static final Food COOKED_DRAGONFLY = food(3, 0.2F).alwaysEdible().build();
    public static final Food FISH_SAUCE = food(0, 0F).alwaysEdible().drink()
            .effect(new MobEffectInstance(MobEffects.HUNGER,200,0), 1.0F).build();
    public static final Food FERMENTED_FISH = food(0, 0F).alwaysEdible()
            .effect(new MobEffectInstance(ModMobEffects.STINKY,10*20), 1F)
            .effect(new MobEffectInstance(ModMobEffects.APPETITE_LOSS,10*20), 1F).build();
    public static final Food PAPAYA_JUICE = food(0, 0F).alwaysEdible().drink().build();
    public static final Food LIME_JUICE = food(0, 0F).alwaysEdible().drink().build();
    public static final Food HONEY_LIME_JUICE = food(0, 0F).alwaysEdible().drink().build();
    public static final Food COCONUT_WATER = food(0, 0F).alwaysEdible().drink().build();
    public static final Food PESTO_SAUCE = food(4, 0.4F).build();
    public static final Food FRIED_DURIAN = food(3, 0.4F).fast().alwaysEdible().build();
    public static final Food SOMTAM = food(14, 0.75F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT,6000,0), 1.0F).build();
    public static final Food LARB = food(14, 0.75F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT,6000,0), 1.0F).build();
    public static final Food CRAB_FRIED_RICE = food(16, 0.80F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT,2400,0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.WATER_BREATHING,1200,0), 1.0F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,9600,0), 1.0F).build();
    public static final Food PHAT_KAPHRAO = food(12, 0.75F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,6000,0), 1.0F).build();
    public static final Food MANGO_STICKY_RICE = food(12, 0.55F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,9600,0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.HASTE,600), 1.0F).build();
    public static final Food PINEAPPLE_FRIED_RICE = food(16, 0.80F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT,2400,0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.REGENERATION,600,0), 1.0F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,9600,0), 1.0F).build();
    public static final Food STIR_FRIED_NOODLE = food(12, 0.55F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,5000,0), 1.0F).build();
    public static final Food DURIAN_CURRY = food(12, 0.8F)
            .effect(new MobEffectInstance(ModEffects.NOURISHMENT,3600,0), 1.0F).build();
    public static final Food DURIAN_CAKE = food(2, 0.1F).fast()
            .effect(new MobEffectInstance(MobEffects.SPEED, 400, 0, false, false), 1.0F).build();
    public static final Food MANGO_PIE = food(3, 0.3F).fast()
            .effect(new MobEffectInstance(MobEffects.SPEED, 600, 0, false, false), 1.0F)
            .effect(new MobEffectInstance(MobEffects.HASTE, 300, 0, false, false), 1.0F).build();
    public static final Food COCONUT_PIE_SLICE = food(3, 0.3F).fast()
            .effect(new MobEffectInstance(MobEffects.SPEED,600,0,false,false), 1.0F).build();
    public static final Food COCONUT_JELLO = food(3, 1F).fast().alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.SPEED,200,0), 1.0F).build();
    public static final Food KHANOM_BABIN = food(3, 1F).fast().alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.SPEED,200,0), 1.0F).build();
    public static final Food OMELETTE = food(8, 0.4F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,6000,0), 1.0F).build();
    public static final Food BASIL_OMELETTE = food(8, 0.55F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,9600,0), 1.0F).build();
    public static final Food BAMBOO_SOUP = food(10, 0.80F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,4800,0), 1.0F).build();
    public static final Food STEAMED_BAMBOO_SHOOT = food(6, 0.60F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,6000,0), 1.0F).build();
    public static final Food BANANA_IN_COCONUT_MILK = food(10, 0.90F)
            .effect(new MobEffectInstance(MobEffects.SPEED,600,0), 1.0F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,6000,0), 1.0F).build();
    public static final Food KHANOM_CHAN = food(3, 1F).fast().alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.SPEED,200,0), 1.0F).build();
    public static final Food COCONUT_MILK_ICE_CREAM = food(3, 0.5F).fast()
            .effect(new MobEffectInstance(MobEffects.SPEED,200,0), 1.0F)
            .effect(new MobEffectInstance(ModEffects.COMFORT,3000,0), 1.0F).build();
    public static final Food SEAFOOD_SAUCE = food(0, 0F).alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.WATER_BREATHING,200,0), 1.0F).build();

    /** Món ăn: dinh dưỡng + cách tiêu thụ. {@code food} null nghĩa là đồ uống không no (nước ép). */
    public record Food(FoodProperties food, Consumable consumable) {
    }

    private static Builder food(int nutrition, float saturation) {
        return new Builder(nutrition, saturation);
    }

    private static final class Builder {
        private final int nutrition;
        private final float saturation;
        private boolean fast;
        private boolean alwaysEdible;
        private boolean drink;
        private final java.util.List<ApplyStatusEffectsConsumeEffect> effects = new java.util.ArrayList<>();

        private Builder(int nutrition, float saturation) {
            this.nutrition = nutrition;
            this.saturation = saturation;
        }

        Builder fast() { this.fast = true; return this; }
        Builder alwaysEdible() { this.alwaysEdible = true; return this; }
        Builder drink() { this.drink = true; return this; }

        Builder effect(MobEffectInstance effect, float chance) {
            effects.add(new ApplyStatusEffectsConsumeEffect(effect, chance));
            return this;
        }

        Food build() {
            FoodProperties.Builder food = new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
            if (alwaysEdible) food.alwaysEdible();
            Consumable.Builder consumable = drink ? Consumables.defaultDrink() : Consumables.defaultFood();
            if (fast) consumable.consumeSeconds(0.8F);
            effects.forEach(consumable::onConsume);
            return new Food(food.build(), consumable.build());
        }
    }
}
