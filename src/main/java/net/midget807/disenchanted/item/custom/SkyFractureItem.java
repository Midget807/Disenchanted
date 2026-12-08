package net.midget807.disenchanted.item.custom;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.entity.LightningBolt;
import org.jspecify.annotations.Nullable;
import org.w3c.dom.Attr;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SkyFractureItem extends Item {
    public SkyFractureItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private final Map<UUID, Integer> fracture_marks = new HashMap<>();
    private final Map<UUID, Long> marking_time = new HashMap<>();

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

        UUID mob_id = mob.getUUID();
        long present_mark_time = mob.level().getGameTime();

        if (present_mark_time - marking_time.getOrDefault(mob_id, 0L) > 20*20) {
            fracture_marks.put(mob_id, 0);
        }
        marking_time.put(mob_id, present_mark_time);

        int mark_count = fracture_marks.getOrDefault(mob_id, 0) + 1;

        if (mark_count >= 7) {
            mark_count = 0;

            if (mob instanceof ServerPlayer serverPlayer) {
                for (int hotbar_slot = 0; hotbar_slot < 9; hotbar_slot++) {
                    ItemStack stack = serverPlayer.getInventory().getItem(hotbar_slot);
                    if (!stack.isEmpty()) {
                        serverPlayer.getCooldowns().addCooldown(stack, 20*5);
                    }
                }


        }
            }
        fracture_marks.put(mob_id, mark_count);

        if (attacker.fallDistance >= 10.0F && mob.level() instanceof ServerLevel serverLevel) {

            LightningBolt bolt = new LightningBolt(EntityTypes.LIGHTNING_BOLT, serverLevel);
            bolt.setPos(mob.getX(), mob.getY(), mob.getZ());
            bolt.setVisualOnly(true);
            serverLevel.addFreshEntity(bolt);
            DamageSource source = serverLevel.damageSources().mobAttack(attacker);
            mob.setInvulnerableTime(0);
            mob.hurtServer(serverLevel, source, 10F);
            mob.addEffect(
                    new MobEffectInstance(
                            MobEffects.SLOWNESS,
                            20,
                            6,
                            false,
                            true,
                            true
                    )
            );
        }

    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof LivingEntity && slot == EquipmentSlot.MAINHAND) {
            ((LivingEntity) owner).addEffect(
                    new MobEffectInstance(
                            MobEffects.SPEED,
                            20,
                            0,
                            false,
                            true,
                            true
                    )

            );
        }


        Holder<Enchantment> lunge = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LUNGE);

        if (itemStack.getEnchantments().getLevel(lunge) != 3) {
            itemStack.enchant(lunge, 3);
        }

    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 4.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -3.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
