package net.midget807.disenchanted.item.custom;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jspecify.annotations.Nullable;

public class DraconianEdgeItem extends Item {
    public DraconianEdgeItem(Properties properties){super(properties.stacksTo(1));}

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

            MobEffectInstance existingeffect = mob.getEffect(MobEffects.FIRE_RESISTANCE);

            if (existingeffect != null && !existingeffect.isInfiniteDuration()) {
                int neweffectduration = existingeffect.getDuration() - 20*60;

                mob.removeEffect(MobEffects.FIRE_RESISTANCE);

                if (neweffectduration > 0) {
                    mob.addEffect(
                            new MobEffectInstance(
                                    MobEffects.FIRE_RESISTANCE,
                                    neweffectduration,
                                    existingeffect.getAmplifier(),
                                    existingeffect.isAmbient(),
                                    existingeffect.isVisible(),
                                    existingeffect.showIcon()
                            )
                    );
                }
            }

    }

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
                            true,
                            true
                    )
            );

            if (((LivingEntity) owner).getHealth() < 6) {
                ((LivingEntity) owner).addEffect(
                        new MobEffectInstance(
                                MobEffects.RESISTANCE,
                                20,
                                1,
                                false,
                                true,
                                true
                        )
                );
            }
            if (owner.level().dimension() == level.NETHER) {
                ((LivingEntity) owner).addEffect(
                        new MobEffectInstance(
                                MobEffects.STRENGTH,
                                20,
                                0,
                                false,
                                true,
                                true
                        )
                );

            }
        }

        Holder<Enchantment> fire_aspect = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT);

        if (itemStack.getEnchantments().getLevel(fire_aspect) != 2) {
            itemStack.enchant(fire_aspect, 2);
        }
    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 7.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
