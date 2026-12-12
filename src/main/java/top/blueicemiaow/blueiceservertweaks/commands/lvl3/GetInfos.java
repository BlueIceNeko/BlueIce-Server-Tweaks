package top.blueicemiaow.blueiceservertweaks.commands.lvl3;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import oshi.ffm.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.software.os.OperatingSystem;
import top.blueicemiaow.blueiceservertweaks.api.Constants;
import top.blueicemiaow.blueiceservertweaks.tools.CommandHelper;
import top.blueicemiaow.blueiceservertweaks.tools.PermissionHelper;
import top.blueicemiaow.blueiceservertweaks.tools.TranslationHelper;

import java.util.Collection;
import java.util.Optional;

public final class GetInfos {
    private GetInfos() {}

    public static String cpu() {
        return cpu(2);
    }

    public static String cpu(int i) {
        CentralProcessor cpu = new SystemInfo().getHardware().getProcessor();
        int multiplier;
        String unit;
        switch (i) {
            case 0 -> {
                multiplier = 1;
                unit = "Hz";
            }
            case 1 -> {
                multiplier = 1000;
                unit = "KHz";
            }
            case 3 -> {
                multiplier = 1000000000;
                unit = "GHz";
            }
            default -> {
                multiplier = 1000000;
                unit = "MHz";
            }
        }
        return TranslationHelper.get("cpu") + '\n' +
                TranslationHelper.format("name", cpu.getProcessorIdentifier().getName()) + '\n' +
                TranslationHelper.format("core", cpu.getPhysicalPackageCount(), cpu.getPhysicalProcessorCount(), cpu.getLogicalProcessorCount()) + '\n' +
                TranslationHelper.format("freq", 1d * cpu.getMaxFreq() / multiplier, unit);
    }

    public static String os() {
        return os(2);
    }

    public static String os(int i) {
        OperatingSystem os = new SystemInfo().getOperatingSystem();
        int multiplier;
        String unit;
        switch (i) {
            case 0 -> {
                multiplier = 1;
                unit = "s";
            }
            case 1 -> {
                multiplier = 60;
                unit = "m";
            }
            case 3 -> {
                multiplier = 86400;
                unit = "d";
            }
            default -> {
                multiplier = 3600;
                unit = "h";
            }
        }
        return TranslationHelper.get("os") + '\n' +
                TranslationHelper.format("name", os.getFamily()) + '\n' +
                TranslationHelper.format("version", os.getVersionInfo().toString()) + '\n' +
                TranslationHelper.format("uptime", 1d * os.getSystemUptime() / multiplier, unit);
    }

    public static String mem() {
        return mem(2);
    }

    public static String mem(int i) {
        Runtime runtime = Runtime.getRuntime();
        long max = runtime.maxMemory();
        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        long used = total - free;
        int multiplier;
        String unit;
        switch (i) {
            case 0 -> {
                multiplier = 1;
                unit = "B";
            }
            case 1 -> {
                multiplier = 1024;
                unit = "KiB";
            }
            case 3 -> {
                multiplier = 1073741824;
                unit = "GiB";
            }
            default -> {
                multiplier = 1048576;
                unit = "MiB";
            }
        }
        return TranslationHelper.get("mem") + '\n' +
                TranslationHelper.format("max", (double) max / multiplier, unit) + '\n' +
                TranslationHelper.format("total", 1d * total / multiplier, unit) + '\n' +
                TranslationHelper.format("free", 1d * free / multiplier, unit) + '\n' +
                TranslationHelper.format("used", 1d * used / multiplier, unit) + '\n' +
                TranslationHelper.format("percentage", 100d * used / total);
    }

    public static String jvm() {
        return TranslationHelper.get("jvm") + '\n' +
                TranslationHelper.format("name", System.getProperty("java.vm.name")) + '\n' +
                TranslationHelper.format("version", System.getProperty("java.version")) + '\n' +
                TranslationHelper.format("vendor", System.getProperty("java.vendor"));
    }

    public static String mc() {
        return TranslationHelper.get("mc") + '\n' +
                mc("minecraft", "Minecraft") + '\n' +
                mc("fabricloader", "Fabric Loader") + '\n' +
                mc("fabric-api", "Fabric API") + '\n' +
                mc(Constants.MODID, "BlueIce Server Tweaks");
    }

    public static String mc(String id, String name) {
        Optional<ModContainer> mod = FabricLoader.getInstance().getModContainer(id);
        return name + ' ' + (mod.isPresent() ? mod.get().getMetadata().getVersion().getFriendlyString() : TranslationHelper.get("not_found"));
    }

    public static String mods() {
        StringBuilder sb = new StringBuilder().append(TranslationHelper.get("mods")).append('\n');
        Collection<ModContainer> mods = FabricLoader.getInstance().getAllMods();
        mods.forEach(mod -> sb.append(mod.getMetadata().getId()).append(' ').append(mod.getMetadata().getVersion().getFriendlyString()).append('\n'));
        return sb.append(TranslationHelper.format("count", mods.size())).toString();
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext, Commands.CommandSelection environment) {
        dispatcher.register(Commands.literal("getinfos").requires(Commands.hasPermission(PermissionHelper.ADMINS)).executes(arguments -> {
            CommandHelper.log(arguments, cpu());
            CommandHelper.log(arguments, os());
            CommandHelper.log(arguments, mem());
            CommandHelper.log(arguments, jvm());
            CommandHelper.log(arguments, mc());
            return 0;
        }).then(Commands.literal("cpu").executes(arguments -> {
            CommandHelper.log(arguments, cpu());
            return 0;
        }).then(Commands.literal("Hz").executes(arguments -> {
            CommandHelper.log(arguments, cpu(0));
            return 0;
        })).then(Commands.literal("KHz").executes(arguments -> {
            CommandHelper.log(arguments, cpu(1));
            return 0;
        })).then(Commands.literal("MHz").executes(arguments -> {
            CommandHelper.log(arguments, cpu(2));
            return 0;
        })).then(Commands.literal("GHz").executes(arguments -> {
            CommandHelper.log(arguments, cpu(3));
            return 0;
        }))).then(Commands.literal("os").executes(arguments -> {
            CommandHelper.log(arguments, os());
            return 0;
        }).then(Commands.literal("s").executes(arguments -> {
            CommandHelper.log(arguments, os(0));
            return 0;
        })).then(Commands.literal("m").executes(arguments -> {
            CommandHelper.log(arguments, os(1));
            return 0;
        })).then(Commands.literal("h").executes(arguments -> {
            CommandHelper.log(arguments, os(2));
            return 0;
        })).then(Commands.literal("d").executes(arguments -> {
            CommandHelper.log(arguments, os(3));
            return 0;
        }))).then(Commands.literal("mem").executes(arguments -> {
            CommandHelper.log(arguments, mem());
            return 0;
        }).then(Commands.literal("B").executes(arguments -> {
            CommandHelper.log(arguments, mem(0));
            return 0;
        })).then(Commands.literal("KiB").executes(arguments -> {
            CommandHelper.log(arguments, mem(1));
            return 0;
        })).then(Commands.literal("MiB").executes(arguments -> {
            CommandHelper.log(arguments, mem(2));
            return 0;
        })).then(Commands.literal("GiB").executes(arguments -> {
            CommandHelper.log(arguments, mem(3));
            return 0;
        }))).then(Commands.literal("jvm").executes(arguments -> {
            CommandHelper.log(arguments, jvm());
            return 0;
        })).then(Commands.literal("mc").executes(arguments -> {
            CommandHelper.log(arguments, mc());
            return 0;
        })).then(Commands.literal("mods").executes(arguments -> {
            CommandHelper.log(arguments, mods());
            return 0;
        })));
    }
}
