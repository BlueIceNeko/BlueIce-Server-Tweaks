package top.blueicemiaow.blueiceservertweaks.commands.lvl3;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.StringArgument;
import top.blueicemiaow.blueiceservertweaks.BlueIceServerTweaks;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.PostOperation;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

public final class BIST {
    private BIST() {}

    private static void set(CommandContext<CommandSourceStack> arguments, String function, boolean enabled) {
        ConfigHelper.set(function, enabled);
        ConfigHelper.write();
        CommandHelper.log(arguments, TranslationHelper.format("set", TranslationHelper.get(function), function, ConfigHelper.get(function)), TranslationHelper.get("update"));
        if (Config.experiments.contains(function)) {
            CommandHelper.log(arguments, TranslationHelper.get("experiment"));
        }
        if (Config.requiresRestart.contains(function)) {
            CommandHelper.log(arguments, TranslationHelper.get("require_restart"));
        }
        if (Config.posts.get(function) instanceof PostOperation post) {
            post.run(arguments.getSource().getLevel(), enabled);
        }
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        LiteralArgumentBuilder<CommandSourceStack> builder = Commands.literal("bist").requires(Commands.hasPermission(PermissionHelper.ADMINS)).then(Commands.literal("language").then(Commands.argument("language", StringArgument.word()).executes(arguments -> {
            BlueIceServerTweaks.config.language = StringArgument.getString(arguments, "language");
            ConfigHelper.write();
            CommandHelper.log(arguments, TranslationHelper.format("set_language", BlueIceServerTweaks.config.language), TranslationHelper.get("update"));
            return 0;
        }))).then(Commands.literal("reload").executes(arguments -> {
            ConfigHelper.read();
            CommandHelper.log(arguments, TranslationHelper.get("read_config"), TranslationHelper.get("update"));
            return 0;
        })).then(Commands.literal(Constants.WILDCARD).then(Commands.argument("enabled", BooleanArgument.bool()).executes(arguments -> {
            boolean enabled = BooleanArgument.getBool(arguments, "enabled");
            for (String function : Config.defaultConfig.functions.keySet()) {
                set(arguments, function, enabled);
            }
            return 0;
        })));
        for (String function : Config.defaultConfig.functions.keySet()) {
            builder.then(Commands.literal(function).executes(arguments -> {
                CommandHelper.log(arguments, TranslationHelper.format("get", TranslationHelper.get(function), function, ConfigHelper.get(function)));
                return 0;
            }).then(Commands.argument("enabled", BooleanArgument.bool()).executes(arguments -> {
                set(arguments, function, BooleanArgument.getBool(arguments, "enabled"));
                return 0;
            })));
        }
        dispatcher.register(builder);
    }
}
