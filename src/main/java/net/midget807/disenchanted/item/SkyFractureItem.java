package net.midget807.disenchanted.item;

import net.midget807.disenchanted.registry.DisenchantedModEffects;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundEventRegistration;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.*;

public class SkyFractureItem extends Item {
    public SkyFractureItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private final Map<UUID, Integer> fracture_marks = new HashMap<>();
    private final Map<UUID, Long> marking_time = new HashMap<>();

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

        if (mob instanceof ServerPlayer target_player) {

            if (target_player.isBlocking()) {
                target_player.stopUsingItem();

                target_player.getCooldowns().addCooldown(new ItemStack(Items.SHIELD), 20*8);

                double dx = attacker.getX() - target_player.getX();
                double dz = attacker.getZ() - target_player.getZ();
                DamageSource source = attacker.createDamageSource();
                target_player.knockback(0.7, dx, dz, source, 0.0F);

                target_player.addEffect(
                        new MobEffectInstance(
                                MobEffects.MINING_FATIGUE,
                                20*2,
                                0,
                                false,
                                true,
                                true
                        )
                );

                target_player.level().playSound(
                        null,
                        target_player.getX(),
                        target_player.getY(),
                        target_player.getZ(),
                        SoundEvents.IRON_GOLEM_REPAIR,
                        SoundSource.MASTER,
                        1.0F,
                        0.6F
                );
            }

        }

        if (attacker.fallDistance >= 10.0F && mob.level() instanceof ServerLevel serverLevel) {

            LightningBolt bolt = new LightningBolt(EntityTypes.LIGHTNING_BOLT, serverLevel);
            bolt.setPos(mob.getX(), mob.getY(), mob.getZ());
            bolt.setVisualOnly(true);
            serverLevel.addFreshEntity(bolt);
            serverLevel.addFreshEntity(bolt);
            DamageSource source = attacker.createDamageSource();
            mob.setInvulnerableTime(0);
            mob.hurtServer(serverLevel, source, 15.0F);
            mob.addEffect(
                    new MobEffectInstance(
                            DisenchantedModEffects.STUN,
                            20*2,
                            0,
                            false,
                            true,
                            true
                    )
            );
            serverLevel.sendParticles(
                    ParticleTypes.ELECTRIC_SPARK,
                    mob.getX(),
                    mob.getY() + 1.5,
                    mob.getZ(),
                    25,
                    1.0,
                    0.5,
                    1.0,
                    0.03
            );
            attacker.addEffect(
                    new MobEffectInstance(
                            MobEffects.SLOW_FALLING,
                            20,
                            0,
                            false,
                            true,
                            true
                    )
            );
        }

    }

    private final Map<UUID, Long> last_Triggered = new HashMap<>();
    private final Set<UUID> keysHeld = new HashSet<>();

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof ServerPlayer player && (slot == EquipmentSlot.MAINHAND)) {
            ((LivingEntity) owner).addEffect(
                    new MobEffectInstance(
                            MobEffects.SPEED,
                            20*5,
                            0,
                            false,
                            false,
                            true
                    )
            );

            var input = player.getLastClientInput();
            boolean pressed = input.shift() && input.jump();

            if (!pressed) {
                keysHeld.remove(player.getUUID());
            } else if (keysHeld.add(player.getUUID())
                    && player.fallDistance == 0 && !player.getAbilities().flying) {

                long now = level.getGameTime();
                Long last = last_Triggered.get(player.getUUID());

                if (last == null || now - last >= 20 * 60) {
                    last_Triggered.put(player.getUUID(), now);

                     Vec3 action = player.getKnownMovement();
                     player.setDeltaMovement(action.x, 2.0, action.z);
                     player.connection.send(new ClientboundSetEntityMotionPacket(player));

                     player.level().playSound(
                             null,
                             player.getX(),
                             player.getY(),
                             player.getZ(),
                             SoundEvents.BREEZE_JUMP,
                             SoundSource.MASTER,
                             0.8F,
                             1.0F
                     );

                     level.sendParticles(
                             ParticleTypes.GUST,
                             player.getX(),
                             player.getY() + 0.5,
                             player.getZ(),
                             5,
                             0.2,
                             0.5,
                             0.2,
                             0.05
                     );
                 }
                 else {
                     player.level().playSound(
                             null,
                             player.getX(),
                             player.getY(),
                             player.getZ(),
                             SoundEvents.ALLAY_HURT,
                             SoundSource.MASTER,
                             0.4F,
                             0.5F
                     );
                 }


             }
        }


        Holder<Enchantment> lunge = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LUNGE);

        if (itemStack.getEnchantments().getLevel(lunge) != 3) {
            itemStack.enchant(lunge, 3);
        }

        Component defaultName = itemStack.getItem().components().get(DataComponents.CUSTOM_NAME);

        if (defaultName != null && !defaultName.equals(itemStack.get(DataComponents.CUSTOM_NAME))) {
            itemStack.set(DataComponents.CUSTOM_NAME, defaultName);
        }

    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 5.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -3.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(Identifier.fromNamespaceAndPath("disenchanted", "sky_fracture_fall_reduction"), -0.5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
