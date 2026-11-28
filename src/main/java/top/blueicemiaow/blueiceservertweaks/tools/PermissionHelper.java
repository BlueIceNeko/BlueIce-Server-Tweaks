package top.blueicemiaow.blueiceservertweaks.tools;

import com.google.gson.JsonSyntaxException;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import top.blueicemiaow.blueiceservertweaks.BlueIceServerTweaks;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.References;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;

public class PermissionHelper {
    public static final String PREFIX = "config/permissions";
    public static final String SUFFIX = ".json";
    public static final String PERM_CREATE_ERROR = "Unable to create permission file!";
    public static final String PERM_READ_ERROR = "Unable to read permission file!";
    public static final String PERM_WRITE_ERROR = "Unable to write permission file!";
    public static final String PERM_PARSE_ERROR = "Unable to parse permission file!";

    public static final PermissionCheck GAMEMASTERS = new PermissionCheck.Require(Permissions.COMMANDS_GAMEMASTER);
    public static final PermissionCheck ADMINS = new PermissionCheck.Require(Permissions.COMMANDS_ADMIN);

    public static boolean check(ServerPlayer player, String command) {
        return !ConfigHelper.get(Config.permission_system) || Commands.hasPermission(GAMEMASTERS).test(player.createCommandSourceStack()) || get(player, command);
    }

    public static boolean get(ServerPlayer player, String command) {
        init(player);
        return References.permissions.get(player.getUUID()).getOrDefault(command, false);
    }

    public static void set(ServerPlayer player, String command, boolean permission) {
        init(player);
        References.permissions.get(player.getUUID()).put(command, permission);
        write(player);
    }

    public static void init(ServerPlayer player) {
        if (!References.permissions.containsKey(player.getUUID())) {
            read(player);
        }
    }

    @SuppressWarnings("unchecked")
    public static void read(ServerPlayer player) {
        Path path = Paths.get(PREFIX);
        if (!Files.exists(path)) {
            try {
                Files.createDirectory(path);
            } catch (IOException e) {
                BlueIceServerTweaks.WRAPPER.error(PERM_CREATE_ERROR);
                e.printStackTrace();
                return;
            }
        }
        Path file = Paths.get("%s/%s%s".formatted(PREFIX, player.getStringUUID(), SUFFIX));
        if (!Files.exists(file)) {
            Path oldFile = Paths.get("%s/%s%s".formatted(PREFIX, CommandHelper.getEntityInfos(player), SUFFIX));
            if (!Files.exists(oldFile)) {
                References.permissions.put(player.getUUID(), new HashMap<>());
                return;
            }
            try {
                Files.move(oldFile, file, StandardCopyOption.ATOMIC_MOVE);
                BlueIceServerTweaks.WRAPPER.info("Successfully renamed old permission file.");
            } catch (IOException e) {
                Constants.WRAPPER.warn("Unable to rename old permission file.");
                e.printStackTrace();
                file = oldFile;
            }
        }
        String json;
        try {
            json = Files.readString(file);
        } catch (IOException e) {
            Constants.WRAPPER.error(PERM_READ_ERROR);
            e.printStackTrace();
            References.permissions.put(player.getUUID(), new HashMap<>());
            return;
        }
        try {
            References.permissions.put(player.getUUID(), Constants.GSON.fromJson(json, HashMap.class));
        } catch (JsonSyntaxException e) {
            Constants.WRAPPER.error(PERM_PARSE_ERROR);
            e.printStackTrace();
            References.permissions.put(player.getUUID(), new HashMap<>());
        }

    }

    public static void write(ServerPlayer player) {
        Path path = Paths.get(PREFIX);
        if (!Files.exists(path)) {
            try {
                Files.createDirectory(path);
            } catch (IOException e) {
                Constants.WRAPPER.error(PERM_CREATE_ERROR);
                e.printStackTrace();
                return;
            }
        }
        Path file = Paths.get("%s/%s%s".formatted(PREFIX, player.getStringUUID(), SUFFIX));
        if (!Files.exists(file)) {
            try {
                Files.createFile(file);
            } catch (IOException e) {
                Constants.WRAPPER.error(PERM_CREATE_ERROR);
                e.printStackTrace();
                return;
            }
        }
        String json = Constants.GSON.toJson(References.permissions.get(player.getUUID()));
        try {
            Files.writeString(file, json);
        } catch (IOException e) {
            Constants.WRAPPER.error(PERM_WRITE_ERROR);
            e.printStackTrace();
        }
    }
}
