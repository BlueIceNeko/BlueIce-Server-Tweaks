package top.blueicemiaow.blueiceservertweaks.commands.lvl0;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;

public final class Name {
    private Name() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("name").then(Commands.argument("name", StringArgument.greedyString()).executes(arguments -> {
            if (arguments.getSource().getEntity() instanceof ServerPlayer player && PermissionHelper.check(player, "name")) {
                player.getMainHandItem().set(DataComponents.CUSTOM_NAME, Component.literal(StringArgument.getString(arguments, "name")));
            }
            return 0;
        })));
    }
}
