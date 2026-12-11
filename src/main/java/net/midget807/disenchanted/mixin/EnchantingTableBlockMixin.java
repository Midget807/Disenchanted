package net.midget807.disenchanted.mixin;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.registry.DisenchantedLootTables;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(EnchantingTableBlock.class )
public abstract class EnchantingTableBlockMixin {

    @Inject( method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    public void replaceMenu(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult,
            CallbackInfoReturnable<InteractionResult> cir) {

        if (level instanceof ServerLevel serverLevel) {

            if (player.isHolding(Items.AMETHYST_SHARD)) {
                    //evil dark magicery for echo shard
                if (player.experienceLevel > 10) {

                    ItemStack heldItem = player.getItemHeldByArm(player.DEFAULT_MAIN_HAND);

                    //ty yibin im stealing your code and particle effects <3

                    heldItem.shrink(1);

                    ItemStack dropStack = new ItemStack(Items.ECHO_SHARD);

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
                            SoundEvents.LIGHTNING_BOLT_IMPACT,
                            SoundSource.BLOCKS,
                            0.5F,
                            1.5F
                    );

                    serverLevel.playSound(
                            null,
                            pos,
                            SoundEvents.WARDEN_DEATH,
                            SoundSource.BLOCKS,
                            1.0F,
                            0.5F
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.SOUL,
                            pos.getX() + 0.5,
                            pos.getY() + 1.0,
                            pos.getZ() + 0.5,
                            25,
                            0.5,
                            1,
                            0.5,
                            0.05
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.SOUL_FIRE_FLAME,
                            pos.getX() + 0.5,
                            pos.getY() + 1.0,
                            pos.getZ() + 0.5,
                            50,
                            0.5,
                            1,
                            0.5,
                            0.05
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.ENCHANT,
                            pos.getX() + 0.5,
                            pos.getY() + 1.0,
                            pos.getZ() + 0.5,
                            50,
                            1,
                            1.5,
                            1,
                            0.05
                    );

                    //using the table consumes 260 exp points and 5 levels.
                    //this is equivilent to exactly 15 levels if you have 15levels, but means the cost scales so that
                    //if you have more levels, it consumes more experience
                    //so you cant just get 50 levels and spam it constantly
                    player.giveExperiencePoints(-260);
                    player.giveExperienceLevels(-5);

                } else {

                    player.sendOverlayMessage(Component.literal("You need at least 15 levels to transmutate an amethyst shard.").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)));

                    serverLevel.playSound(
                            null,
                            pos,
                            SoundEvents.ALLAY_HURT,
                            SoundSource.BLOCKS,
                            0.4F,
                            0.8F
                    );

                }

            } else {
                //gamble for armor trims
                if (player.experienceLevel > 39) {
                    //LARGE GAMBLE

                    //this is ripped DIRECTLY from the trial spawner code and i have no idea how it works
                    LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(DisenchantedLootTables.GAMBLE_LARGE);
                    LootParams params = new LootParams.Builder(serverLevel).create(LootContextParamSets.EMPTY);
                    ObjectArrayList<ItemStack> lootDrops = lootTable.getRandomItems(params);

                    //uh this is a terrible way of doing this but there should always be exactly ONE non-empty drop from the gamble loot table so it shouldnt fail
                    ItemStack dropStack = lootDrops.getFirst();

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
                            SoundEvents.TOTEM_USE,
                            SoundSource.BLOCKS,
                            0.5F,
                            0.8F
                    );

                    serverLevel.playSound(
                            null,
                            pos,
                            SoundEvents.PLAYER_LEVELUP,
                            SoundSource.BLOCKS,
                            0.1F,
                            0.5F
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.WITCH,
                            pos.getX() + 0.5,
                            pos.getY() + 0.8,
                            pos.getZ() + 0.5,
                            40,
                            0.3,
                            0.3,
                            0.3,
                            0.05
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.SOUL_FIRE_FLAME,
                            pos.getX() + 0.5,
                            pos.getY() + 1,
                            pos.getZ() + 0.5,
                            70,
                            0.1,
                            0.1,
                            0.1,
                            0.1
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.ENCHANT,
                            pos.getX() + 0.5,
                            pos.getY() + 1.5,
                            pos.getZ() + 0.5,
                            150,
                            1,
                            1,
                            1,
                            0.05
                    );

                    //a large gamble consumes 2010 points (amount of exp points between lvls 25 and 40) and an additional 3 levels
                    //so it should set you to level 22 if you use it at level 40
                    player.giveExperiencePoints(-2010);
                    player.giveExperienceLevels(-3);

                } else if (player.experienceLevel > 14) {
                    //smol gamble

                    //this is ripped DIRECTLY from the trial spawner code and i have no idea how it works
                    LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(DisenchantedLootTables.GAMBLE_SMALL);
                    LootParams params = new LootParams.Builder(serverLevel).create(LootContextParamSets.EMPTY);
                    ObjectArrayList<ItemStack> lootDrops = lootTable.getRandomItems(params);

                    //uh this is a terrible way of doing this but there should always be exactly ONE non-empty drop from the gamble loot table so it shouldnt fail
                    ItemStack dropStack = lootDrops.getFirst();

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
                            SoundEvents.DRAGON_FIREBALL_EXPLODE,
                            SoundSource.BLOCKS,
                            0.5F,
                            0.8F
                    );

                    serverLevel.playSound(
                            null,
                            pos,
                            SoundEvents.PLAYER_LEVELUP,
                            SoundSource.BLOCKS,
                            0.1F,
                            0.5F
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.HAPPY_VILLAGER,
                            pos.getX() + 0.5,
                            pos.getY() + 0.8,
                            pos.getZ() + 0.5,
                            15,
                            0.3,
                            0.3,
                            0.3,
                            0.05
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.COPPER_FIRE_FLAME,
                            pos.getX() + 0.5,
                            pos.getY() + 1,
                            pos.getZ() + 0.5,
                            30,
                            0.1,
                            0.1,
                            0.1,
                            0.1
                    );

                    serverLevel.sendParticles(
                            ParticleTypes.ENCHANT,
                            pos.getX() + 0.5,
                            pos.getY() + 1.5,
                            pos.getZ() + 0.5,
                            50,
                            1,
                            1,
                            1,
                            0.05
                    );

                    //using the table consumes 260 exp points and 5 levels.
                    //this is equivilent to exactly 15 levels if you have 15levels, but means the cost scales so that
                    //if you have more levels, it consumes more experience
                    //so you cant just get 50 levels and spam it constantly
                    player.giveExperiencePoints(-260);
                    player.giveExperienceLevels(-5);

                } else {

                    player.sendOverlayMessage(Component.literal("You need at least 15 levels to conjure an armor trim.").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)));

                    serverLevel.playSound(
                            null,
                            pos,
                            SoundEvents.ALLAY_HURT,
                            SoundSource.BLOCKS,
                            0.4F,
                            0.8F
                    );
                }
            }
        }

        cir.setReturnValue(InteractionResult.SUCCESS);
    }
}
