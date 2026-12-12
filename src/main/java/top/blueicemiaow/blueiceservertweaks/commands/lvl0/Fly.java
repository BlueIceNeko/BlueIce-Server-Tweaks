package top.blueicemiaow.blueiceservertweaks.commands.lvl0;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.server.level.ServerPlayer;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.References;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

import java.util.UUID;

public final class Fly {
    private Fly() {}

    public static void set(ServerPlayer player, boolean enabled) {
        UUID uuid = player.getUUID();
        if (enabled) {
            References.fly.add(uuid);
        } else {
            References.fly.remove(uuid);
        }
        update(player, enabled);
    }

    public static void update(ServerPlayer player, boolean enabled) {
        if (!player.isCreative()) {
            player.getAbilities().mayfly = enabled;
            if (enabled) {
                Constants.WRAPPER.info(TranslationHelper.format("fly_enabled", CommandHelper.getEntityInfos(player)));
            } else {
                player.getAbilities().flying = false;
                Constants.WRAPPER.info(TranslationHelper.format("fly_disabled", CommandHelper.getEntityInfos(player)));
            }
            player.onUpdateAbilities();
        }
    }

    public static void update(ServerPlayer player) {
        update(player, PermissionHelper.check(player, "fly") && References.fly.contains(player.getUUID()));
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("fly").then(Commands.argument("enabled", BooleanArgument.bool()).executes(arguments -> {
            if (arguments.getSource().getEntity() instanceof ServerPlayer player && PermissionHelper.check(player, "fly")) {
                set(player, BooleanArgument.getBool(arguments, "enabled"));
            }
            return 0;
        })));
    }
}
