package net.midget807.disenchanted.effect;

import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class HaemorrhagedEffect extends MobEffect {
    public HaemorrhagedEffect(MobEffectCategory category, int colour) {
        super(category, colour);
        this.addAttributeModifier(Attributes.MAX_HEALTH, Identifier.fromNamespaceAndPath("disenchanted","haemorrhaged_health_reduction"), -6.0, AttributeModifier.Operation.ADD_VALUE);
    }


    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return super.shouldApplyEffectTickThisTick(tickCount, amplification);
    }
}
