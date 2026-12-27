package net.midget807.disenchanted.item.charter;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.world.event.EnvoyAscensionManager;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CandleBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EffigyItem extends Item {
    public EffigyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        List<BlockPos> candlePositions = new ArrayList<>();
        this.checkCandlePositions(level, candlePositions, player.getOnPos());
        if (candlePositions.size() == 8 && checkDeepslatePositions(level, player.getOnPos()) && this.checkRawGold(level, player.getOnPos()) && level instanceof ServerLevel serverLevel) {
            EnvoyAscensionManager.EnvoyAscensionEvent event = new EnvoyAscensionManager.EnvoyAscensionEvent(UUID.randomUUID(), 0, player.getUUID(), player.getOnPos());
            EnvoyAscensionManager manager = EnvoyAscensionManager.getManager(serverLevel.getServer());
            manager.addEvent(event);
            player.getItemInHand(hand).shrink(1);
            level.playSound(null, player.getOnPos(), SoundEvents.ENCHANTMENT_TABLE_USE, player.getSoundSource(), 1.0f, 1.0f);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private void checkCandlePositions(Level level, List<BlockPos> candlePositions, BlockPos pos) {
        for (int y = -3; y < 4; y++) {
            for (int x = -3; x < 4; x++) {
                BlockPos checkPos = pos.offset(x, 1, y);
                switch (y) {
                    case -3, 3: {
                        if (x == 0) {
                            if (level.getBlockState(checkPos).is(BlockTags.CANDLES) && level.getBlockState(checkPos).getValue(CandleBlock.LIT)) {
                                candlePositions.add(checkPos);
                            }
                        }
                        break;
                    }
                    case -2, 2: {
                        if (x == -2 || x == 2) {
                            if (level.getBlockState(checkPos).is(BlockTags.CANDLES) && level.getBlockState(checkPos).getValue(CandleBlock.LIT)) {
                                candlePositions.add(checkPos);
                            }
                        }
                        break;
                    }
                    case 0: {
                        if (x == -3 || x == 3) {
                            if (level.getBlockState(checkPos).is(BlockTags.CANDLES) && level.getBlockState(checkPos).getValue(CandleBlock.LIT)) {
                                candlePositions.add(checkPos);
                            }
                        }
                        break;
                    }
                    default: {
                        break;
                    }
                }
            }
        }
    }

    private boolean checkRawGold(Level level, BlockPos pos) {
        return level.getBlockState(pos).is(Blocks.RAW_GOLD_BLOCK);
    }

    private boolean checkDeepslatePositions(Level level, BlockPos pos) {
        List<BlockPos> deepslatePositions = new ArrayList<>();
        for (int y = -3; y < 4; y++) {
            for (int x = -3; x < 4; x++) {
                BlockPos checkPos = pos.offset(x, 0, y);
                switch (y) {
                    case -1, 1, -3, 3: {
                        if (x == 0) {
                            if (level.getBlockState(checkPos).is(Blocks.CHISELED_DEEPSLATE)) {
                                deepslatePositions.add(checkPos);
                            }
                        }
                        break;
                    }
                    case -2, 2: {
                        if (x == -2 || x == 2) {
                            if (level.getBlockState(checkPos).is(Blocks.CHISELED_DEEPSLATE)) {
                                deepslatePositions.add(checkPos);
                            }
                        }
                        break;
                    }
                    case 0: {
                        if (x == -3 || x == 3 || x == -1 || x == 1) {
                            if (level.getBlockState(checkPos).is(Blocks.CHISELED_DEEPSLATE)) {
                                deepslatePositions.add(checkPos);
                            }
                        }
                        break;
                    }
                    default: {
                        break;
                    }
                }
            }
        }
        return deepslatePositions.size() == 12;
    }
}
