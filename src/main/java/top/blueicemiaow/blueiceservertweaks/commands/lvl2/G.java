package top.blueicemiaow.blueiceservertweaks.commands.lvl2;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.commands.arguments.item.ItemInput;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

public final class G {
    private G() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("g").requires(Commands.hasPermission(PermissionHelper.GAMEMASTERS)).then(Commands.argument("item", ItemArgument.item()).executes(arguments -> {
            if (arguments.getSource().getEntity() instanceof ServerPlayer player) {
                ItemInput item = ItemArgument.getItem(arguments, "item");
                player.getInventory().add(item.createItemStack(new ItemStack(item.item()).getMaxStackSize()));
                Constants.WRAPPER.info(TranslationHelper.format("g", CommandHelper.getEntityInfos(player), item.item().getRegisteredName()));
            }
            return 0;
        })));
    }
}
