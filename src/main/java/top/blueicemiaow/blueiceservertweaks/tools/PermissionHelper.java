package top.blueicemiaow.blueiceservertweaks.tools;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import top.blueicemiaow.blueiceservertweaks.BlueIceServerTweaks;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.References;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

public class PermissionHelper {
    public static final Path DIR = Paths.get("config/permissions");

    public static final String PERM_CREATE_ERROR = "Unable to create permission file!";
    public static final String PERM_READ_ERROR = "Unable to read permission file!";
    public static final String PERM_WRITE_ERROR = "Unable to write permission file!";
    public static final String PERM_PARSE_ERROR = "Unable to parse permission file!";

    public static final Type permissionsType = new TypeToken<Map<String, Boolean>>() {}.getType();

    public static final PermissionCheck GAMEMASTERS = new PermissionCheck.Require(Permissions.COMMANDS_GAMEMASTER);
    public static final PermissionCheck ADMINS = new PermissionCheck.Require(Permissions.COMMANDS_ADMIN);

    public static boolean check(ServerPlayer player, String permission) {
        return !ConfigHelper.get(Config.permission_system) || Commands.hasPermission(GAMEMASTERS).test(player.createCommandSourceStack()) || get(player, permission);
    }

    public static boolean get(ServerPlayer player, String permission) {
        return References.defaultPermissions.containsKey(permission) && getPermissions(player).computeIfAbsent(permission, References.defaultPermissions::get);
    }

    public static void set(ServerPlayer player, String permission, boolean enabled) {
        getPermissions(player).put(permission, enabled);
    }

    public static HashMap<String, Boolean> getPermissions(ServerPlayer player) {
        return References.permissions.getOrDefault(player.getUUID(), read(player));
    }

    public static boolean register(String permission, boolean enabled) {
        if (References.defaultPermissions.containsKey(permission)) {
            return false;
        }
        References.defaultPermissions.put(permission, enabled);
        return true;
    }

    public static HashMap<String, Boolean> read(ServerPlayer player) {
        Path file = DIR.resolve("%s.json".formatted(player.getStringUUID()));
        HashMap<String, Boolean> map;
        if (!Files.exists(file)) {
            Path oldFile = DIR.resolve("%s.json".formatted(CommandHelper.getEntityInfos(player)));
            if (!Files.exists(oldFile)) {
                map = new HashMap<>(References.defaultPermissions);
                References.permissions.put(player.getUUID(), map);
                return map;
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
        try {
            map = new HashMap<>(Constants.GSON.fromJson(Files.readString(file), permissionsType));
        } catch (IOException e) {
            Constants.WRAPPER.error(PERM_READ_ERROR);
            e.printStackTrace();
            map = new HashMap<>(References.defaultPermissions);
        } catch (JsonSyntaxException e) {
            Constants.WRAPPER.error(PERM_PARSE_ERROR);
            e.printStackTrace();
            map = new HashMap<>(References.defaultPermissions);
        }
        References.permissions.put(player.getUUID(), map);
        return map;
    }

    public static void write(ServerPlayer player) {
        try {
            Files.createDirectories(DIR);
        } catch (IOException e) {
            Constants.WRAPPER.error(PERM_CREATE_ERROR);
            e.printStackTrace();
            return;
        }
        Path file = DIR.resolve("%s.json".formatted(player.getStringUUID()));
        if (!Files.exists(file)) {
            try {
                Files.createFile(file);
            } catch (IOException e) {
                Constants.WRAPPER.error(PERM_CREATE_ERROR);
                e.printStackTrace();
                return;
            }
        }
        try {
            Files.writeString(file, Constants.GSON.toJson(References.permissions.get(player.getUUID())));
        } catch (IOException e) {
            Constants.WRAPPER.error(PERM_WRITE_ERROR);
            e.printStackTrace();
        }
    }
}
