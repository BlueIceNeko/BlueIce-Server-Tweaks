package top.blueicemiaow.blueiceservertweaks.commands.lvl2;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

public final class GM {
    private GM() {}

    public static void set(ServerPlayer player, GameType gamemode) {
        player.setGameMode(gamemode);
        Constants.WRAPPER.info(TranslationHelper.format("gm", CommandHelper.getEntityInfos(player), gamemode.getName()));
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("gm").requires(Commands.hasPermission(PermissionHelper.GAMEMASTERS)).then(Commands.argument("gamemode", StringArgument.word()).executes(arguments -> {
            if (arguments.getSource().getEntity() instanceof ServerPlayer player) {
                String gamemode = StringArgument.getString(arguments, "gamemode");
                if (gamemode.equals("0") || gamemode.equals("s") || gamemode.equals(GameType.SURVIVAL.getName())) {
                    set(player, GameType.SURVIVAL);
                } else if (gamemode.equals("1") || gamemode.equals("c") || gamemode.equals(GameType.CREATIVE.getName())) {
                    set(player, GameType.CREATIVE);
                } else if (gamemode.equals("2") || gamemode.equals("a") || gamemode.equals(GameType.ADVENTURE.getName())) {
                    set(player, GameType.ADVENTURE);
                } else if (gamemode.equals("3") || gamemode.equals(GameType.SPECTATOR.getName())) {
                    set(player, GameType.SPECTATOR);
                } else {
                    player.sendSystemMessage(Component.literal(TranslationHelper.format("unknown_gamemode", gamemode)), false);
                }
            }
            return 0;
        })));
    }
}
