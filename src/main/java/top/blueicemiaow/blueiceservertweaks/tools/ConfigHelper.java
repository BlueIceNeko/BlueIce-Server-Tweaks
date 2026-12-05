package top.blueicemiaow.blueiceservertweaks.tools;

import com.google.gson.JsonSyntaxException;
import top.blueicemiaow.blueiceservertweaks.BlueIceServerTweaks;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Constants;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ConfigHelper {
    private ConfigHelper() {}

    public static final Path DIR = Paths.get("config");
    public static final Path FILE = DIR.resolve("bist.json");

    public static final String CFG_CREATE_ERROR = "Unable to create config file!";
    public static final String CFG_READ_ERROR = "Unable to read config file!";
    public static final String CFG_WRITE_ERROR = "Unable to write config file!";
    public static final String CFG_PARSE_ERROR = "Unable to parse config file!";

    public static boolean get(String function) {
        return BlueIceServerTweaks.config != null && BlueIceServerTweaks.config.get(function);
    }

    public static void set(String function, boolean enabled) {
        BlueIceServerTweaks.config.set(function, enabled);
    }

    public static Config read() {
        Config config;
        try {
            config = Constants.GSON.fromJson(Files.readString(FILE), Config.class);
        } catch (IOException e) {
            Constants.WRAPPER.error(CFG_READ_ERROR);
            e.printStackTrace();
            config = new Config(Config.defaultConfig);
        } catch (JsonSyntaxException e) {
            Constants.WRAPPER.error(CFG_PARSE_ERROR);
            e.printStackTrace();
            config = new Config(Config.defaultConfig);
        }
        return BlueIceServerTweaks.config = config;
    }

    public static void write() {
        try {
            Files.createDirectories(DIR);
        } catch (IOException e) {
            Constants.WRAPPER.error(CFG_CREATE_ERROR);
            e.printStackTrace();
            return;
        }
        if (!Files.exists(FILE)) {
            try {
                Files.createFile(FILE);
            } catch (IOException e) {
                Constants.WRAPPER.error(CFG_CREATE_ERROR);
                e.printStackTrace();
                return;
            }
        }
        try {
            Files.writeString(FILE, Constants.GSON.toJson(BlueIceServerTweaks.config));
        } catch (IOException e) {
            Constants.WRAPPER.error(CFG_WRITE_ERROR);
            e.printStackTrace();
        }
    }
}
