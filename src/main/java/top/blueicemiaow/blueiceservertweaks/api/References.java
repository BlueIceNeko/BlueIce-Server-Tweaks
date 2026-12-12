package top.blueicemiaow.blueiceservertweaks.api;

import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.minecraft.core.BlockPos;

import java.util.*;

public final class References {
    private References() {}

    // Dynamic
    public static final HashMap<UUID, HashMap<String, Boolean>> permissions = new HashMap<>();
    public static final HashMap<String, LoggerWrapper> wrappers = new HashMap<>();
    public static final HashSet<UUID> fly = new HashSet<>();
    public static final HashMap<UUID, Integer> k = new HashMap<>();
    public static final HashMap<UUID, Integer> respawnImmunity = new HashMap<>();
    public static final HashMap<BlockPos, BlockPos> bonemealPos = new HashMap<>();
    public static final HashMap<UUID, Integer> arrowPayloads = new HashMap<>();
    public static final HashMap<BlockPos, Integer> bookCounts = new HashMap<>();

    // Static
    public static final HashMap<String, Boolean> defaultPermissions = new HashMap<>(Map.ofEntries(
            Map.entry("compass",  false),
            Map.entry("craft",    false),
            Map.entry("fly",      false),
            Map.entry("goto",     false),
            Map.entry("hat",      false),
            Map.entry("head",     false),
            Map.entry("k",        false),
            Map.entry("name",     false),
            Map.entry("painting", false),
            Map.entry("sudo",     false)
    ));
    public static final HashMap<String, Pair<String, Integer>> stews = new HashMap<>(Map.ofEntries(
            Map.entry("minecraft:night_vision",         new Pair<>("minecraft:night_vision",    3600)),
            Map.entry("minecraft:long_night_vision",    new Pair<>("minecraft:night_vision",    9600)),
            Map.entry("minecraft:invisibility",         new Pair<>("minecraft:invisibility",    3600)),
            Map.entry("minecraft:long_invisibility",    new Pair<>("minecraft:invisibility",    9600)),
            Map.entry("minecraft:leaping",              new Pair<>("minecraft:leaping",         3600)),
            Map.entry("minecraft:long_leaping",         new Pair<>("minecraft:leaping",         9600)),
            Map.entry("minecraft:fire_resistance",      new Pair<>("minecraft:fire_resistance", 3600)),
            Map.entry("minecraft:long_fire_resistance", new Pair<>("minecraft:fire_resistance", 9600)),
            Map.entry("minecraft:swiftness",            new Pair<>("minecraft:swiftness",       3600)),
            Map.entry("minecraft:long_swiftness",       new Pair<>("minecraft:swiftness",       9600)),
            Map.entry("minecraft:slowness",             new Pair<>("minecraft:slowness",        1800)),
            Map.entry("minecraft:long_slowness",        new Pair<>("minecraft:slowness",        4800)),
            Map.entry("minecraft:water_breathing",      new Pair<>("minecraft:water_breathing", 3600)),
            Map.entry("minecraft:long_water_breathing", new Pair<>("minecraft:water_breathing", 9600)),
            Map.entry("minecraft:healing",              new Pair<>("minecraft:healing",         0)),
            Map.entry("minecraft:harming",              new Pair<>("minecraft:harming",         0)),
            Map.entry("minecraft:poison",               new Pair<>("minecraft:poison",          900)),
            Map.entry("minecraft:long_poison",          new Pair<>("minecraft:poison",          1800)),
            Map.entry("minecraft:regeneration",         new Pair<>("minecraft:regeneration",    900)),
            Map.entry("minecraft:long_regeneration",    new Pair<>("minecraft:regeneration",    1800)),
            Map.entry("minecraft:strength",             new Pair<>("minecraft:strength",        3600)),
            Map.entry("minecraft:long_strength",        new Pair<>("minecraft:strength",        9600)),
            Map.entry("minecraft:weakness",             new Pair<>("minecraft:weakness",        1800)),
            Map.entry("minecraft:long_weakness",        new Pair<>("minecraft:weakness",        4800)),
            Map.entry("minecraft:slow_falling",         new Pair<>("minecraft:slow_falling",    1800)),
            Map.entry("minecraft:long_slow_falling",    new Pair<>("minecraft:slow_falling",    4800)),
            Map.entry("minecraft:luck",                 new Pair<>("minecraft:luck",            6000)),
            Map.entry("minecraft:wind_charged",         new Pair<>("minecraft:wind_charged",    3600)),
            Map.entry("minecraft:weaving",              new Pair<>("minecraft:weaving",         3600)),
            Map.entry("minecraft:oozing",               new Pair<>("minecraft:oozing",          3600)),
            Map.entry("minecraft:infested",             new Pair<>("minecraft:infested",        3600))
    ));
    public static final HashMap<String, Translation> translations = new HashMap<>();
    public static final HashSet<EntrypointContainer<Entrypoint>> entrypoints = new HashSet<>();
}
