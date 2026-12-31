package net.midget807.disenchanted.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.midget807.disenchanted.item.ShardType;
import net.minecraft.commands.CommandSourceStack;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ShardTypeSuggestionProvider implements SuggestionProvider<CommandSourceStack> {
    public static final Iterable<String> SHARD_TYPE_IDS = List.of(
            ShardType.FRACTURED.id(),
            ShardType.ABYSSOPALEGIC.id(),
            ShardType.INFERNAL.id(),
            ShardType.COVERTOUS.id(),
            ShardType.HERETIC.id()
    );

    @Override
    public CompletableFuture<Suggestions> getSuggestions(CommandContext<CommandSourceStack> context, SuggestionsBuilder builder) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();

        for (String id : SHARD_TYPE_IDS) {
            builder.suggest(id);
        }

        return builder.buildFuture();
    }
}
