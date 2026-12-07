package net.midget807.disenchanted.item.custom;

import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class InfernalShardItem extends Item {
    public InfernalShardItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {

        Level level = context.getLevel();
        Player player = context.getPlayer();
        ItemStack itemStack = context.getItemInHand();
        BlockPos pos = context.getClickedPos();

        if (level.getBlockState(pos).is(Blocks.REINFORCED_DEEPSLATE)) {
            if (level instanceof ServerLevel serverLevel) {

                ItemStack dropStack = new ItemStack(DisenchantedItems.DRACONIAN_EDGE);

                ItemEntity itemEntity = new ItemEntity(
                        serverLevel,
                        pos.getX() + 0.5,
                        pos.getY() + 1.5,
                        pos.getZ() + 0.5,
                        dropStack
                );

                serverLevel.addFreshEntity(itemEntity);

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.END_PORTAL_SPAWN,
                        SoundSource.MASTER,
                        1.0F,
                        0.8F
                );

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.TOTEM_USE,
                        SoundSource.MASTER,
                        1.0F,
                        0.5F
                );

                serverLevel.sendParticles(
                        ParticleTypes.SOUL,
                        pos.getX() + 0.5,
                        pos.getY() + 3.0,
                        pos.getZ() + 0.5,
                        75,
                        0.5,
                        1,
                        0.5,
                        0.05
                );

                serverLevel.sendParticles(
                        ParticleTypes.SOUL_FIRE_FLAME,
                        pos.getX() + 0.5,
                        pos.getY() + 3.0,
                        pos.getZ() + 0.5,
                        250,
                        0.5,
                        1,
                        0.5,
                        0.05
                );

                serverLevel.sendParticles(
                        ParticleTypes.ENCHANT,
                        pos.getX() + 0.5,
                        pos.getY() + 3.0,
                        pos.getZ() + 0.5,
                        350,
                        1,
                        1.5,
                        1,
                        0.05
                );

                if (player !=null) {
                    player.addEffect(new MobEffectInstance(
                            MobEffects.GLOWING,
                            20*600,
                            0,
                            false,
                            true,
                            true
                            )

                    );
                }
                itemStack.shrink((1));
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}