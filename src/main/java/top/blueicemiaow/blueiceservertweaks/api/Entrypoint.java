package top.blueicemiaow.blueiceservertweaks.api;

import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

@FunctionalInterface
public interface Entrypoint {
    void onEntrypointLoad() throws Exception;

    default boolean registerFunction(String function) {
        return this.registerFunction(function, false);
    }

    default boolean registerFunction(String function, boolean enabled) {
        return Config.register(function, enabled);
    }

    default boolean registerPermission(String permission) {
        return this.registerPermission(permission, false);
    }

    default boolean registerPermission(String permission, boolean enabled) {
        return PermissionHelper.register(permission, enabled);
    }

    default boolean addTranslation(String key, Translation translation) {
        return TranslationHelper.add(key, translation);
    }
}
