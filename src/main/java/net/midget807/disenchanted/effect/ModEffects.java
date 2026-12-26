package net.midget807.disenchanted.effect;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import java.util.IllformedLocaleException;

public class ModEffects {

    public static final Holder<MobEffect> STUN = registerMobEffect("stun", new StunEffect(MobEffectCategory.HARMFUL, 0xFFFFFF));
    public static final Holder<MobEffect> ILL_FATED = registerMobEffect("ill_fated", new IllFatedEffect(MobEffectCategory.HARMFUL, 0x006400));

    private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(DisenchantedMain.MOD_ID, name), effect);
    }

    public static void registerEffects() {
        DisenchantedMain.LOGGER.info("Effects registration for" + DisenchantedMain.MOD_ID);
        IllFatedEffect.register();
    }
}
