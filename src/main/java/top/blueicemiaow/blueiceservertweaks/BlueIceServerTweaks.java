package top.blueicemiaow.blueiceservertweaks;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.api.Entrypoint;
import top.blueicemiaow.blueiceservertweaks.api.LoggerWrapper;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;
import top.blueicemiaow.blueiceservertweaks.tools.Register;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

public class BlueIceServerTweaks implements ModInitializer {
    public static final Logger LOGGER = LogManager.getLogger();
    public static final LoggerWrapper WRAPPER = Constants.WRAPPER;
    public static final String ENTRYPOINT = Constants.ENTRYPOINT;

    public static Config config = null;

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing BlueIce Server Tweaks...");
        TranslationHelper.init();
        FabricLoader.getInstance().getEntrypointContainers(ENTRYPOINT, Entrypoint.class).forEach(container -> container.getEntrypoint().onEntrypointLoad());
        ConfigHelper.read();
        WRAPPER.info(TranslationHelper.get("read_config"));
        Register.commands();
        WRAPPER.info(TranslationHelper.get("register_commands"));
        Register.events();
        WRAPPER.info(TranslationHelper.get("register_events"));
        Register.tick();
        WRAPPER.info(TranslationHelper.get("register_tick"));
        Register.post();
        WRAPPER.info(TranslationHelper.get("register_post"));
    }
}
