package top.blueicemiaow.blueiceservertweaks.commands.lvl3;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import top.blueicemiaow.blueiceservertweaks.api.LoggerWrapper;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;

public final class LoggerCommand {
    private LoggerCommand() {}

    public static final Logger LOGGER = LogManager.getLogger();
    public static final LoggerWrapper CONSOLE = new LoggerWrapper(LOGGER, "CONSOLE");

    private static LoggerWrapper getWrapper(CommandContext<CommandSourceStack> arguments) {
        return CommandHelper.getEntityWrapper(arguments.getSource().getEntity());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("logger").requires(Commands.hasPermission(PermissionHelper.ADMINS)).then(Commands.literal("info").then(Commands.argument("log", StringArgument.greedyString()).executes(arguments -> {
            getWrapper(arguments).info(StringArgument.getString(arguments, "log"));
            return 0;
        }))).then(Commands.literal("warn").then(Commands.argument("log", StringArgument.greedyString()).executes(arguments -> {
            getWrapper(arguments).warn(StringArgument.getString(arguments, "log"));
            return 0;
        }))).then(Commands.literal("error").then(Commands.argument("log", StringArgument.greedyString()).executes(arguments -> {
            getWrapper(arguments).error(StringArgument.getString(arguments, "log"));
            return 0;
        }))).then(Commands.argument("log", StringArgument.greedyString()).executes(arguments -> {
            getWrapper(arguments).info(StringArgument.getString(arguments, "log"));
            return 0;
        })));
    }
}
