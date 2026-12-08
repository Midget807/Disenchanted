package net.midget807.disenchanted.item.custom;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ScyllaItem extends TridentItem {
    public ScyllaItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private final Map<UUID, Integer> abyssal_marks = new HashMap<>();
    private final Map<UUID, Long> marking_time = new HashMap<>();

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);
        //Poison application on hit
        mob.addEffect(
                new MobEffectInstance(
                        MobEffects.POISON,
                20*3,
                0,
                false,
                true,
                true
                )
        );

        UUID mob_id = mob.getUUID();
        long present_mark_time = mob.level().getGameTime();

        if (present_mark_time - marking_time.getOrDefault(mob_id, 0L) > 20*10) {
            abyssal_marks.put(mob_id, 0);
        }
        marking_time.put(mob_id, present_mark_time);

        int mark_count = abyssal_marks.getOrDefault(mob_id, 0) + 1;

        if (mark_count >= 5) {
            mark_count = 0;

            Vec3 towardAttacker = attacker.position().subtract(mob.position());
            Vec3 direction = new Vec3(towardAttacker.x, 0, towardAttacker.z).normalize();
            double pull_strength = 0.4;

            mob.push(direction.x * pull_strength, 0.25, direction.z * pull_strength);


            if (mob.level() instanceof ServerLevel serverLevel) {
                DamageSource source = serverLevel.damageSources().mobAttack(attacker);
                mob.setInvulnerableTime(0);
                mob.hurtServer(serverLevel, source, 7F);
                mob.addEffect(
                        new MobEffectInstance(
                                MobEffects.GLOWING,
                                20*1,
                                0,
                                false,
                                true,
                                true
                        )
                );
                mob.level().playSound(
                        null,
                        mob.getX(),
                        mob.getY(),
                        mob.getZ(),
                        SoundEvents.ELDER_GUARDIAN_CURSE,
                        SoundSource.MASTER,
                        1.25F,
                        1.0F
                );

            }

        }

        abyssal_marks.put(mob_id, mark_count);


    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof LivingEntity ownerEntity && slot == EquipmentSlot.MAINHAND) {
            AABB area = ownerEntity.getBoundingBox().inflate(5.0);

            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, area, entity -> entity != ownerEntity && entity.isInWater());

            for (LivingEntity target : targets) {
                target.addEffect(
                        new MobEffectInstance(
                                MobEffects.WEAKNESS,
                                20*5,
                                0,
                                false,
                                true,
                                true
                        )
                );
            }
        }

        Holder<Enchantment> riptide = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.RIPTIDE);

        if (itemStack.getEnchantments().getLevel(riptide) != 2) {
            itemStack.enchant(riptide, 2);
        }

    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 6.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.WATER_MOVEMENT_EFFICIENCY, new AttributeModifier(Identifier.fromNamespaceAndPath("disenchanted", "scylla_movement"),1.0,AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
