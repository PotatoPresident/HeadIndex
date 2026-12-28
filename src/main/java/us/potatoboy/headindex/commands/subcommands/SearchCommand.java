package us.potatoboy.headindex.commands.subcommands;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import us.potatoboy.headindex.BuildableCommand;
import us.potatoboy.headindex.commands.HIPermissions;
import us.potatoboy.headindex.gui.HeadGui;

public class SearchCommand implements BuildableCommand {
    @Override
    public LiteralCommandNode<CommandSourceStack> build() {
        return Commands.literal("search")
                .requires(HIPermissions.COMMAND_SEARCH)
                .then(Commands.argument("term", StringArgument.word())
                        .executes(SearchCommand::openSearch))
                .build();
    }

    public static int openSearch(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        new HeadGui(context.getSource().getPlayerOrException()).openSearch(StringArgument.getString(context, "term"));

        return 1;
    }
}
