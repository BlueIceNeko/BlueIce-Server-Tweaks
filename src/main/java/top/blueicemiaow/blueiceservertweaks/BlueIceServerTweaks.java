package top.blueicemiaow.blueiceservertweaks;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import top.blueicemiaow.blueiceservertweaks.api.*;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;
import top.blueicemiaow.blueiceservertweaks.tools.Register;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

import java.util.List;

public class BlueIceServerTweaks implements ModInitializer {
    public static final Logger LOGGER = LogManager.getLogger();
    public static final LoggerWrapper WRAPPER = Constants.WRAPPER;
    public static final String ENTRYPOINT = Constants.ENTRYPOINT;

    public static Config config = null;

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing BlueIce Server Tweaks...");
        TranslationHelper.init();
        ConfigHelper.read();
        WRAPPER.info(TranslationHelper.get("read_config"));
        List<EntrypointContainer<Entrypoint>> containers = FabricLoader.getInstance().getEntrypointContainers(ENTRYPOINT, Entrypoint.class);
        containers.forEach(container -> {
            ModMetadata mod = container.getProvider().getMetadata();
            try {
                container.getEntrypoint().onEntrypointLoad();
                References.entrypoints.add(container);
                WRAPPER.info("%s%s(%s)%s%s".formatted(TranslationHelper.get("load_entrypoint"), mod.getName(), mod.getId(), TranslationHelper.get("of"), container.getDefinition()));
            } catch (Exception e) {
                WRAPPER.warn("%s%s(%s)%s%s".formatted(TranslationHelper.get("fail_entrypoint"), mod.getName(), mod.getId(), TranslationHelper.get("of"), container.getDefinition()));
            }
        });
        if (!References.entrypoints.isEmpty()) {
            WRAPPER.info("%s%d".formatted(TranslationHelper.get("load_entrypoints"), References.entrypoints.size()));
        }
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
