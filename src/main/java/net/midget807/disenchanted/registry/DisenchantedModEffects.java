package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.effect.HaemorrhagedEffect;
import net.midget807.disenchanted.effect.IllFatedEffect;
import net.midget807.disenchanted.effect.StunEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class DisenchantedModEffects {

    public static final Holder<MobEffect> STUN = registerMobEffect("stun", new StunEffect(MobEffectCategory.HARMFUL, 0xFFFFFF));
    public static final Holder<MobEffect> ILL_FATED = registerMobEffect("ill_fated", new IllFatedEffect(MobEffectCategory.HARMFUL, 0x006400));
    public static final Holder<MobEffect> HAEMORRHAGED = registerMobEffect("haemorrhaged", new HaemorrhagedEffect(MobEffectCategory.HARMFUL, 0x8B0000));

    private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(DisenchantedMain.MOD_ID, name), effect);
    }

    public static void registerEffects() {
        DisenchantedMain.LOGGER.info("Effects registration for" + DisenchantedMain.MOD_ID);
        IllFatedEffect.register();
    }
}
