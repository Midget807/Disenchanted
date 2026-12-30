package net.midget807.disenchanted.command;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.midget807.disenchanted.item.ShardType;

public class ShardTypeArgumentType implements ArgumentType<ShardType> {
    @Override
    public ShardType parse(StringReader reader) throws CommandSyntaxException {
        try {
            String string = reader.readUnquotedString();

            string = string.trim();

            ShardType shardType = ShardType.byId(string);

            return shardType;
        } catch (Exception e) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherParseException().create("Invalid argument");
        }
    }
}
