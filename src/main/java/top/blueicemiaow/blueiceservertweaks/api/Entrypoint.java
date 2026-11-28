package top.blueicemiaow.blueiceservertweaks.api;

@FunctionalInterface
public interface Entrypoint {
    void onEntrypointLoad();

    default boolean registerFunction(String function) {
        return this.registerFunction(function, false);
    }

    default boolean registerFunction(String function, boolean enabled) {
        if (Config.defaultConfig.has(function)) {
            return false;
        }
        Config.defaultConfig.set(function, enabled);
        return true;
    }
}
