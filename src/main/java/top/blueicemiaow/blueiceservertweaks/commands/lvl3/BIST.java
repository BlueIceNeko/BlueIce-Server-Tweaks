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
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

public class BIST {
    private static final String SET = "set";
    private static final String UPDATE = "update";
    private static final String GET = "get";
    private static final String ENABLED = "enabled";
    private static final String LANGUAGE = "language";

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        LiteralArgumentBuilder<CommandSourceStack> builder = Commands.literal("bist").requires(Commands.hasPermission(PermissionHelper.ADMINS)).then(Commands.literal(LANGUAGE).then(Commands.argument(LANGUAGE, StringArgument.word()).executes(arguments -> {
            BlueIceServerTweaks.config.language = StringArgument.getString(arguments, LANGUAGE);
            ConfigHelper.write();
            CommandHelper.log(arguments, "%s%s%s".formatted(LANGUAGE, TranslationHelper.get(SET), BlueIceServerTweaks.config.language), TranslationHelper.get(UPDATE));
            return 0;
        }))).then(Commands.literal("reload").executes(arguments -> {
            ConfigHelper.read();
            CommandHelper.log(arguments, TranslationHelper.get("read_config"), TranslationHelper.get(UPDATE));
            return 0;
        })).then(Commands.literal(Constants.WILDCARD).then(Commands.argument(ENABLED, BooleanArgument.bool()).executes(arguments -> {
            boolean enabled = BooleanArgument.getBool(arguments, ENABLED);
            for (String function : Config.defaultConfig.functions.keySet()) {
                set(arguments, function, enabled);
            }
            return 0;
        })));
        for (String function : Config.defaultConfig.functions.keySet()) {
            builder.then(Commands.literal(function).executes(arguments -> {
                CommandHelper.log(arguments, "%s(%s)%s%b".formatted(TranslationHelper.get(function), function, TranslationHelper.get(GET), ConfigHelper.get(function)));
                return 0;
            }).then(Commands.argument(ENABLED, BooleanArgument.bool()).executes(arguments -> {
                set(arguments, function, BooleanArgument.getBool(arguments, ENABLED));
                return 0;
            })));
        }
        dispatcher.register(builder);
    }

    public static void set(CommandContext<CommandSourceStack> arguments, String function, boolean enabled) {
        ConfigHelper.set(function, enabled);
        ConfigHelper.write();
        CommandHelper.log(arguments, "%s(%s)%s%b".formatted(TranslationHelper.get(function), function, TranslationHelper.get(SET), ConfigHelper.get(function)), TranslationHelper.get(UPDATE));
        if (Config.experiments.contains(function)) {
            CommandHelper.log(arguments, TranslationHelper.get("experiment"));
        }
        if (Config.requiresRestart.contains(function)) {
            CommandHelper.log(arguments, TranslationHelper.get("require_restart"));
        }
        if (Config.posts.get(function) instanceof Config.PostOperation post) {
            post.run(arguments.getSource().getLevel(), enabled);
        }
    }
}
