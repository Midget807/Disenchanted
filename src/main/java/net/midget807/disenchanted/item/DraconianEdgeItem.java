package net.midget807.disenchanted.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DraconianEdgeItem extends Item {
    public DraconianEdgeItem(Properties properties){super(properties.stacksTo(1));}

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

        MobEffectInstance existingEffect = mob.getEffect(MobEffects.FIRE_RESISTANCE);

        if (existingEffect != null && !existingEffect.isInfiniteDuration()) {
            int newEffectDuration = existingEffect.getDuration() - Mth.floor(20 * 60 * attacker.getSwingAnimation(0.0f));

            mob.removeEffect(MobEffects.FIRE_RESISTANCE);

            if (newEffectDuration > 0) {
                mob.addEffect(
                        new MobEffectInstance(
                                MobEffects.FIRE_RESISTANCE,
                                newEffectDuration,
                                existingEffect.getAmplifier(),
                                existingEffect.isAmbient(),
                                existingEffect.isVisible(),
                                existingEffect.showIcon()
                        )
                );
            }
        }

        mob.igniteForSeconds(2);
    }

    private final Map<UUID, Long> last_Triggered = new HashMap<>();

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof LivingEntity ownerEntity && slot == EquipmentSlot.MAINHAND) {

            ((LivingEntity) owner).addEffect(
                    new MobEffectInstance(
                            MobEffects.FIRE_RESISTANCE,
                            20,
                            0,
                            false,
                            false,
                            true
                    )
            );

            // Could probs use the itemCooldown like pearls rather than gametime since thats buggy. If anything lags, the gametime will lag too.
            long trigger = level.getGameTime();
            long last_trigger= last_Triggered.getOrDefault(owner.getUUID(), -1L);
            boolean ability_ready = last_trigger == -1L || trigger - last_trigger >= 20 * 150;

            if (((LivingEntity) owner).getHealth() < 6 && ability_ready) {
                ((LivingEntity) owner).addEffect(
                        new MobEffectInstance(
                                MobEffects.RESISTANCE,
                                20*10,
                                2,
                                false,
                                true,
                                true
                        )
                );
                last_Triggered.put(owner.getUUID(), trigger);
                owner.level().playSound(
                        null,
                        owner.getX(),
                        owner.getY(),
                        owner.getZ(),
                        SoundEvents.TRIAL_SPAWNER_OMINOUS_ACTIVATE,
                        SoundSource.MASTER,
                        1.0F,
                        1.0F
                );
            }
        }
    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 7.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}

