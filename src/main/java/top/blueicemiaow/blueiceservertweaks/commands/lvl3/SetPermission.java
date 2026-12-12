package top.blueicemiaow.blueiceservertweaks.commands.lvl3;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.selector.EntitySelector;
import net.minecraft.server.level.ServerPlayer;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.References;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

import java.util.Collection;

public final class SetPermission {
    private SetPermission() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        RequiredArgumentBuilder<CommandSourceStack, EntitySelector> builder = Commands.argument("player", EntityArgument.players());
        builder.then(Commands.literal(Constants.WILDCARD).then(Commands.argument("enabled", BooleanArgument.bool()).executes(arguments -> {
            Collection<ServerPlayer> players = EntityArgument.getPlayers(arguments, "player");
            boolean enabled = BooleanArgument.getBool(arguments, "enabled");
            for (ServerPlayer player : players) {
                for (String permission : References.defaultPermissions.keySet()) {
                    PermissionHelper.set(player, permission, enabled);
                }
                PermissionHelper.write(player);
                CommandHelper.log(arguments, TranslationHelper.format("set_permissions", CommandHelper.getEntityInfos(player), enabled), TranslationHelper.get("update_permission"));
            }
            return 0;
        })));
        for (String permission : References.defaultPermissions.keySet()) {
            builder.then(Commands.literal(permission).executes(arguments -> {
                Collection<ServerPlayer> players = EntityArgument.getPlayers(arguments, "player");
                for (ServerPlayer player : players) {
                    CommandHelper.log(arguments, TranslationHelper.format("get_permission", CommandHelper.getEntityInfos(player), permission, PermissionHelper.get(player, permission)));
                }
                return 0;
            }).then(Commands.argument("enabled", BooleanArgument.bool()).executes(arguments -> {
                Collection<ServerPlayer> players = EntityArgument.getPlayers(arguments, "player");
                boolean enabled = BooleanArgument.getBool(arguments, "enabled");
                for (ServerPlayer player : players) {
                    PermissionHelper.set(player, permission, enabled);
                    CommandHelper.log(arguments, TranslationHelper.format("set_permission", CommandHelper.getEntityInfos(player), permission, enabled), TranslationHelper.get("update_permission"));
                }
                return 0;
            })));
        }
        dispatcher.register(Commands.literal("setperm").requires(Commands.hasPermission(PermissionHelper.ADMINS)).then(builder));
    }
}
