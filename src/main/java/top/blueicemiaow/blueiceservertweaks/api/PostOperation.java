package top.blueicemiaow.blueiceservertweaks.api;

import net.minecraft.server.level.ServerLevel;

@FunctionalInterface
public interface PostOperation {
    void run(ServerLevel level, boolean enabled);
}
