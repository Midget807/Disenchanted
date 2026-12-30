package net.midget807.disenchanted.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class EnchantedEchoShardItem extends Item {
    public EnchantedEchoShardItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private static final TagKey<Item> MYTHICS = TagKey.create(
            Registries.ITEM, Identifier.fromNamespaceAndPath("disenchanted", "mythics"));

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        if (!level.getBlockState(pos).is(Blocks.REINFORCED_DEEPSLATE)) {
            return super.useOn(context);
        }

        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        boolean found = false;

        for (ServerPlayer target : serverLevel.getServer().getPlayerList().getPlayers()) {
            if (hasMythic(target)) {
                target.addEffect(new MobEffectInstance(
                        MobEffects.GLOWING,
                        20*60*10,
                        0,
                        false,
                        true,
                        false));
                found = true;
            }
        }

        if (!found) {
            serverLevel.playSound(
                    null,
                    pos,
                    SoundEvents.ALLAY_HURT,
                    SoundSource.MASTER,
                    0.8F,
                    0.5F
            );
            return InteractionResult.FAIL;
        }

        serverLevel.playSound(
                null,
                pos,
                SoundEvents.ENCHANTMENT_TABLE_USE,
                SoundSource.MASTER,
                1.0F,
                0.9F
        );
        context.getItemInHand().consume(1, context.getPlayer());
        return InteractionResult.SUCCESS;
    }

        private static boolean hasMythic (ServerPlayer player){
            Inventory inventory = player.getInventory();
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                if (inventory.getItem(i).is(MYTHICS)) return true;
            }
            return false;
        }
    }
