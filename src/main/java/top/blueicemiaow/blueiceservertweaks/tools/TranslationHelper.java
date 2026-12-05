package top.blueicemiaow.blueiceservertweaks.tools;

import top.blueicemiaow.blueiceservertweaks.BlueIceServerTweaks;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.References;
import top.blueicemiaow.blueiceservertweaks.api.Translation;

import java.text.MessageFormat;

public final class TranslationHelper {
    private TranslationHelper() {}

    public static void init() {
        // Base
        add("read_config", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Config loaded.", "配置已读取。"}
        ));
        add("write_config", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Config written.", "配置已写入。"}
        ));
        add("load_entrypoint", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Loaded entrypoint {2} from {0} ({1}).", "已从 {0}（{1}）加载入口点 {2}。"}
        ));
        add("fail_entrypoint", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Failed to load entrypoint {2} from {0} ({1}).", "无法从 {0}（{1}）加载入口点 {2}。"}
        ));
        add("load_entrypoints", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Loaded all {0,number,#} entrypoint(s).", "已加载全部 {0,number,#} 个入口点。"}
        ));
        add("register_commands", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Commands registered.", "命令已注册。"}
        ));
        add("register_events", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Events registered.", "事件已注册。"}
        ));
        add("register_tick", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Tick operations registered.", "刻操作已注册。"}
        ));
        add("register_post", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Post operations registered.", "事务后操作已注册。"}
        ));

        // Bist
        add("set", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} ({1}) is now set to {2}.", "{0}（{1}）已设置为 {2}。"}
        ));
        add("set_language", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Language is now set to {0}.", "语言已设置为 {0}。"}
        ));
        add("update", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} updated the config.", "{0} 已更新配置。"}
        ));
        add("get", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} ({1}) is now {2}.", "{0}（{1}）当前为 {2}。"}
        ));
        add("experiment", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"This function is an experiment and may not run correctly.", "此功能为实验性内容且可能不会正确运行。"}
        ));
        add("require_restart", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"This function requires server restart to be fully loaded.", "此功能需要服务器重启以完整加载。"}
        ));

        // Compass
        add("location", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Location: {0}", "位置：{0}"}
        ));
        add("get_compass", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} obtained a compass pointing to {1}.", "{0} 获取了一个指向 {1} 的指南针。"}
        ));

        // Fly
        add("fly_enabled", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} enabled flight.", "{0} 已启用飞行。"}
        ));
        add("fly_disabled", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} disabled flight.", "{0} 已禁用飞行。"}
        ));

        // G
        add("g", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} obtained item {1}.", "{0} 获取了物品 {1}。"}
        ));

        // GetInfos - cpu
        add("cpu", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"==== CPU ====", "==== 中央处理器 ===="}
        ));
        add("name", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Name: {0}", "名称：{0}"}
        ));
        add("core", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"PP/PC/LC: {0,number,#}/{1,number,#}/{2,number,#}", "PP/PC/LC：{0,number,#}/{1,number,#}/{2,number,#}"}
        ));
        add("freq", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Frequency: {0,number,0.00}{1}", "频率：{0,number,0.00}{1}"}
        ));

        // GetInfos - os
        add("os", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"==== Operating System ====", "==== 操作系统 ===="}
        ));
        add("version", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Version: {0}", "版本：{0}"}
        ));
        add("uptime", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Uptime: {0,number,0.00}{1}", "运行时长：{0,number,0.00}{1}"}
        ));

        // GetInfos - mc
        add("not_found", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"not found", "未找到"}
        ));

        // GetInfos - mem
        add("mem", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"==== Memory ====", "==== 内存 ===="}
        ));
        add("max", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Max: {0,number,0.00}{1}", "最大值：{0,number,0.00}{1}"}
        ));
        add("total", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Total: {0,number,0.00}{1}", "总计：{0,number,0.00}{1}"}
        ));
        add("free", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Free: {0,number,0.00}{1}", "空闲：{0,number,0.00}{1}"}
        ));
        add("used", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Used: {0,number,0.00}{1}", "已使用：{0,number,0.00}{1}"}
        ));
        add("percentage", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Percentage: {0,number,0.00}%", "百分比：{0,number,0.00}%"}
        ));

        // GetInfos - jvm
        add("jvm", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"==== Java Virtual Machine ====", "==== Java虚拟机 ===="}
        ));
        add("vendor", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Vendor: {0}", "供应商：{0}"}
        ));

        // GetInfos - mc
        add("mc", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"==== Minecraft ====", "==== Minecraft ===="}
        ));

        // GetInfos - mods
        add("mods", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"==== Mods ====", "==== 模组 ===="}
        ));
        add("count", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Mod Count: {0,number,#}", "模组数量：{0,number,#}"}
        ));

        // GM
        add("gm", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} set the gamemode to {1}.", "{0} 已将游戏模式设置为 {1}。"}
        ));
        add("unknown_gamemode", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Unknown gamemode: {0}.", "未知游戏模式：{0}。"}
        ));

        // Goto
        add("goto", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} teleported to {1}.", "{0} 已传送至 {1}。"}
        ));

        // Head
        add("get_head", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} obtained the head of {1}.", "{0} 获取了 {1} 的头。"}
        ));

        // K
        add("killed", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} killed itself.", "{0} 自杀了。"}
        ));
        add("tick", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Run /k again within 5 seconds to kill yourself.", "在 5 秒内再次执行 /k 以自杀。"}
        ));

        // Painting
        add("get_painting", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} obtained painting {1}.", "{0} 获取了画 {1}。"}
        ));

        // SetPermission
        add("set_permission", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"The {1} permission for {0} is now set to {2}.", "已将 {0} 的 {1} 权限设置为 {2}。"}
        ));
        add("set_permissions", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"All permissions for {0} are now set to {1}.", "已将 {0} 的所有权限设置为 {1}。"}
        ));
        add("get_permission", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"The {1} permission for {0} is now {2}.", "{0} 的 {1} 权限当前为 {2}。"}
        ));
        add("update_permission", new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"{0} updated the permissions.", "{0} 已更新权限。"}
        ));

        // Functions
        add(Config.enhanced_can_disable_shield, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Enhanced disable blocking calculation", "增强的阻止格挡计算"}
        ));
        add(Config.enhanced_is_wearing_safe_armor, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Enhanced piglin safe armor judgment", "增强的防猪灵盔甲判定"}
        ));
        add(Config.enhanced_enchanting_exclusion, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Enhanced enchanting exclusion calculation", "增强的附魔台排除计算"}
        ));
        add(Config.enhanced_end_portal, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Enhanced end portal activation", "增强的末地门激活"}
        ));
        add(Config.prevent_rotten_flesh_drop, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent rotten flesh item entity spawn", "阻止腐肉掉落物生成"}
        ));
        add(Config.prevent_poisonous_potato_drop, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent poisonous potato item entity spawn", "阻止毒马铃薯掉落物生成"}
        ));
        add(Config.prevent_anvil_break, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent anvil break", "阻止铁砧破碎"}
        ));
        add(Config.prevent_nether_portal_break, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent nether portal break", "阻止地狱门破碎"}
        ));
        add(Config.prevent_straw_bed_break, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent straw bed break", "阻止麦秆床破碎"}
        ));
        add(Config.prevent_brittle_ice_break, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent brittle ice break", "阻止脆冰破碎"}
        ));
        add(Config.prevent_copper_oxidize, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent copper block family oxidize", "阻止铜块系列氧化"}
        ));
        add(Config.prevent_respawn_point_produce_fire, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent bad respawn point produce fire", "阻止无效重生点起火"}
        ));
        add(Config.prevent_farmland_be_trampled, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent farmland be trampled", "阻止耕地被踩坏"}
        ));
        add(Config.prevent_template_be_consumed, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent smithing template be consumed", "阻止锻造模板被消耗"}
        ));
        add(Config.prevent_villager_be_turned_to_witch, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent villager be turned into witch", "阻止村民被变为女巫"}
        ));
        add(Config.prevent_villager_be_killed_by_zombie, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent villager be killed by zombie without turning into zombie villager", "阻止村民被僵尸杀死而不变成僵尸村民"}
        ));
        add(Config.prevent_cushion_item_entity_produce_vibration, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Prevent cushion item entity produce vibration", "阻止坐垫物品实体震动"}
        ));
        add(Config.remove_anvil_damage_limit, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Remove anvil damage limit", "移除铁砧伤害上限"}
        ));
        add(Config.remove_enchantment_power_limit, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Remove enchantment power limit", "移除附魔能量上限"}
        ));
        add(Config.remove_lead_length_limit, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Remove lead length limit", "移除拴绳长度上限"}
        ));
        add(Config.remove_crop_light_restriction, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Remove crop light restriction", "移除作物光照限制"}
        ));
        add(Config.remove_player_movement_bound, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Remove player movement bound", "移除玩家移动边界"}
        ));
        add(Config.tripwire_hook_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old tripwire hook behavior", "绊线钩行为回退"}
        ));
        add(Config.respawn_immunity_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce respawn immunity time", "重生无敌时间回退"}
        ));
        add(Config.end_ring_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old end island generation", "末地岛屿生成回退"}
        ));
        add(Config.enderman_passenger_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old enderman passenger hurt behavior", "末影人乘客受伤行为回退"}
        ));
        add(Config.enderman_teleport_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old enderman random teleport behavior", "末影人随机传送行为回退"}
        ));
        add(Config.shulker_teleport_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old shulker random teleport behavior", "潜影贝随机传送行为回退"}
        ));
        add(Config.villager_major_positive_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old villager major positive calculation", "村民major_positive计算回退"}
        ));
        add(Config.minecart_drop_fix, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reintroduce old minecart drop behavior", "矿车掉落行为回退"}
        ));
        add(Config.debug_gamerule, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Game rules and world settings for debugging", "用于调试的游戏规则与世界设置"}
        ));
        add(Config.fletching_table_set_stew, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Apply potion in mushroom stew", "在蘑菇煲中下药"}
        ));
        add(Config.fletching_table_tip_arrow, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"New way to make tipped arrow", "制作药箭的新方法"}
        ));
        add(Config.fletching_table_crossbow_assemble_barrel, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Waxed lightning rods as barrels of crossbows", "涂蜡的避雷针作为弩的枪管"}
        ));
        add(Config.straw_bed_explode, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Straw bed can explode in incorrect dimensions", "麦秆床可在其他维度爆炸"}
        ));
        add(Config.carpet_transmit_enchantment_power, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Wool carpet can transmit enchantment power", "羊毛地毯可传输附魔能量"}
        ));
        add(Config.larger_beacon_range, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Larger beacon effect range", "更大的信标效果范围"}
        ));
        add(Config.armor_stand_show_arms, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Armor stand show arms by default", "盔甲架默认展示手臂"}
        ));
        add(Config.linear_repair_cost, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Reduce repair cost to linear increase", "累积惩罚降为线性增加"}
        ));
        add(Config.powerful_bone_meal, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"More powerful bone meal", "更强大的骨粉"}
        ));
        add(Config.bonemealable_cactus, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Bone meal can perform on cactus", "骨粉可催熟仙人掌"}
        ));
        add(Config.bonemealable_sugar_cane, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Bone meal can perform on sugar cane", "骨粉可催熟甘蔗"}
        ));
        add(Config.hoe_harvest_crop, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Crop can be harvested using hoes", "作物可用锄收获"}
        ));
        add(Config.hoe_recycle_ender_eye, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Eye of ender can be recycled using hoes", "末影之眼可用锄回收"}
        ));
        add(Config.hoe_collect_block, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Specified block can be collected using hoes", "特定方块可用锄收集"}
        ));
        add(Config.tnt_arrow, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"TNT as payload of arrows", "TNT作为箭的载荷"}
        ));
        add(Config.fire_charge_arrow, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Fire charge as payload of arrows", "火焰弹作为箭的载荷"}
        ));
        add(Config.ender_pearl_arrow, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Ender pearl as payload of arrows", "末影珍珠作为箭的载荷"}
        ));
        add(Config.smooth_packed_ice_bricks, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Make packed ice bricks series smooth", "使浮冰砖系列变滑"}
        ));
        add(Config.chiseled_bookshelf_provide_enchantment_power, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Chiseled bookshelf can provide enchantment power", "雕纹书架可提供附魔能量"}
        ));
        add(Config.permission_system, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Command permission system", "命令权限系统"}
        ));
        add(Config.sudo, new Translation(
                new String[] {"en_us", "zh_cn"},
                new String[] {"Super user do", "超级用户做"}
        ));
    }

    public static boolean add(String key, Translation translation) {
        if (References.translations.containsKey(key)) {
            return false;
        }
        References.translations.put(key, translation);
        return true;
    }

    public static boolean del(String key) {
        if (References.translations.containsKey(key)) {
            References.translations.remove(key);
            return true;
        }
        return false;
    }

    public static String get(String key) {
        if (References.translations.containsKey(key)) {
            return References.translations.get(key).get(BlueIceServerTweaks.config.language);
        }
        return key;
    }

    public static String format(String key, Object... args) {
        return MessageFormat.format(get(key), args);
    }
}
