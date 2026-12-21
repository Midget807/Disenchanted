package net.midget807.disenchanted.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.midget807.disenchanted.item.RitualManager;
import net.midget807.disenchanted.item.ShardType;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

import static net.minecraft.commands.Commands.CommandSelection;
import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public class RitualDebugCommand {
    public static ArgumentBuilder<CommandSourceStack, ?> execute(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext registryAccess, CommandSelection environment) {
        return literal("ritual")
                .then(literal("reset")
                        .then(argument("ritual_type", new ShardTypeArgumentType())
                                .suggests(new ShardTypeSuggestionProvider())
                                .executes(RitualDebugCommand::executeReset)
                        )
                )
                .then(literal("resetAll")
                        .executes(RitualDebugCommand::executeResetAll)
                );
    }

    private static int executeReset(CommandContext<CommandSourceStack> context) {
        ShardType shardType = context.getArgument("ritual_type", ShardType.class);
        RitualManager.Ritual ritual = null;
        for (RitualManager.Ritual activeRitual : RitualManager.ACTIVE) {
            if (activeRitual.id().equals(shardType.id())) {
                ritual = activeRitual;
            }
        }
        if (ritual != null) {
            RitualManager.reset(context.getSource().getServer(), context.getSource().getLevel(), ritual);
            context.getSource().sendSuccess(() -> Component.literal("Ritual cancelled").withColor(0xFF3333), true);
        }
        return Command.SINGLE_SUCCESS;
    }

    private static int executeResetAll(CommandContext<CommandSourceStack> context) {
        RitualManager.resetAll(context.getSource().getServer(), context.getSource().getLevel());
        context.getSource().sendSuccess(() -> Component.literal("All rituals cancelled").withColor(0xFF3333), true);
        return Command.SINGLE_SUCCESS;
    }
}
