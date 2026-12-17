package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.mobeffect.ModMobEffect;
import net.firemuffin303.thaidelight.common.mobeffect.StinkyMobEffect;
import net.firemuffin303.thaidelight.util.registry.ResourceRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

public class ModMobEffects {
    public static final ResourceRegistry<MobEffect> MOB_EFFECT = ResourceRegistry.create(Registries.MOB_EFFECT, ThaiDelight.MOD_ID);
    public static final ResourceRegistry<Potion> POTION = ResourceRegistry.create(Registries.POTION, ThaiDelight.MOD_ID);

    public static final Holder<MobEffect> STINKY = MOB_EFFECT.registerHolder("stinky", () -> new StinkyMobEffect(MobEffectCategory.HARMFUL, 0xa5997c));
    public static final Holder<MobEffect> APPETITE_LOSS = MOB_EFFECT.registerHolder("appetite_loss", () -> new ModMobEffect(MobEffectCategory.HARMFUL, 0x271e46));

    public static final Holder<Potion> STENCH_POTION = POTION.registerHolder("stench", () -> new Potion("stench",
            new MobEffectInstance(STINKY, 120 * 20), new MobEffectInstance(APPETITE_LOSS, 120 * 20)));
    public static final Holder<Potion> LONG_STENCH_POTION = POTION.registerHolder("long_stench", () -> new Potion("stench",
            new MobEffectInstance(STINKY, 300 * 20), new MobEffectInstance(APPETITE_LOSS, 300 * 20)));
    public static final Holder<Potion> STRONG_STENCH_POTION = POTION.registerHolder("strong_stench", () -> new Potion("stench",
            new MobEffectInstance(STINKY, 50 * 20, 1), new MobEffectInstance(APPETITE_LOSS, 50 * 20, 1)));

    public static void init() {
    }
}
