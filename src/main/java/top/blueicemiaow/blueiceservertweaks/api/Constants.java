package top.blueicemiaow.blueiceservertweaks.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import top.blueicemiaow.blueiceservertweaks.BlueIceServerTweaks;

public final class Constants {
    private Constants() {}

    public static final String MODID = "blueice_server_tweaks";
    public static final String PREFIX = "BIST";
    public static final String ENTRYPOINT = "bist";
    public static final String WILDCARD = "*";
    public static final LoggerWrapper WRAPPER = new LoggerWrapper(BlueIceServerTweaks.LOGGER, PREFIX);
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
}
