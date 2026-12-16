package top.blueicemiaow.blueiceservertweaks.tools;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.LoggerWrapper;
import top.blueicemiaow.blueiceservertweaks.api.References;
import top.blueicemiaow.blueiceservertweaks.commands.lvl3.LoggerCommand;

public final class CommandHelper {
    private CommandHelper() {}

    public static boolean log(Entity entity, String log) {
        Constants.WRAPPER.info(log);
        if (entity instanceof ServerPlayer player) {
            player.sendSystemMessage(Component.literal(log), false);
            return true;
        }
        return false;
    }

    public static boolean log(Entity entity, String log, String logPlayer) {
        if (CommandHelper.log(entity, log)) {
            Constants.WRAPPER.info(CommandHelper.getEntityInfos(entity) + logPlayer);
            return true;
        }
        return false;
    }

    public static boolean log(CommandContext<CommandSourceStack> arguments, String log) {
        return log(arguments.getSource().getEntity(), log);
    }

    public static boolean log(CommandContext<CommandSourceStack> arguments, String log, String logPlayer) {
        return log(arguments.getSource().getEntity(), log, logPlayer);
    }

    public static boolean isSudoEnabled() {
        return ConfigHelper.get(Config.permission_system) && ConfigHelper.get(Config.sudo);
    }

    public static String getEntityInfos(Entity entity) {
        return entity instanceof Entity ? "%s (%s)".formatted(entity.getDisplayName().getString(), entity.getStringUUID()) : "NULL";
    }

    public static LoggerWrapper getEntityWrapper(Entity entity) {
        return entity instanceof Entity ? References.wrappers.computeIfAbsent(entity.getUUID(), uuid -> new LoggerWrapper(LoggerCommand.LOGGER, getEntityInfos(entity))) : LoggerCommand.CONSOLE;
    }

    public static String getLocationString(int x, int y, int z) {
        return "(%d, %d, %d)".formatted(x, y, z);
    }

    public static String getLocationString(double x, double y, double z) {
        return "(%f, %f, %f)".formatted(x, y, z);
    }

    public static String getLocationString(Vec3i location) {
        return getLocationString(location.getX(), location.getY(), location.getZ());
    }

    public static String getLocationString(Vec3 location) {
        return getLocationString(location.x, location.y, location.z);
    }
}
