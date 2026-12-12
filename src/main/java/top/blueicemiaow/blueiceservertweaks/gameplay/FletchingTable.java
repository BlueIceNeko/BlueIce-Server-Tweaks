package top.blueicemiaow.blueiceservertweaks.gameplay;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.SuspiciousStewEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.api.Pair;
import top.blueicemiaow.blueiceservertweaks.api.References;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;

import java.util.List;
import java.util.Optional;

public final class FletchingTable {
    private FletchingTable() {}

    public static InteractionResult setStew(Player entity, Level level, InteractionHand hand, BlockHitResult hitResult) {
        BlockPos pos = hitResult.getBlockPos();
        if (ConfigHelper.get(Config.fletching_table_set_stew) && check(entity, level, pos)) {
            ServerPlayer player = (ServerPlayer) entity;
            ItemStack mainHand = player.getMainHandItem().copy();
            if (mainHand.is(Items.MUSHROOM_STEW)) {
                ItemStack offHand = player.getOffhandItem().copy();
                if (offHand.is(Items.POTION)) {
                    Optional<Holder<Potion>> potion = offHand.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).potion();
                    if (potion.isPresent()) {
                        String potionId = potion.get().getRegisteredName();
                        if (References.stews.containsKey(potionId)) {
                            Pair<String, Integer> pair = References.stews.get(potionId);
                            Optional<Holder.Reference<MobEffect>> effect = BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(pair.left()));
                            if (effect.isPresent()) {
                                ItemStack stew = new ItemStack(Items.SUSPICIOUS_STEW);
                                stew.set(DataComponents.SUSPICIOUS_STEW_EFFECTS, new SuspiciousStewEffects(List.of(new SuspiciousStewEffects.Entry(effect.get(), pair.right()))));
                                stew.setCount(mainHand.getCount());
                                player.setItemInHand(InteractionHand.MAIN_HAND, stew);
                                ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
                                bottle.setCount(1);
                                player.setItemInHand(InteractionHand.OFF_HAND, bottle);
                                player.getInventory().setChanged();
                                return InteractionResult.SUCCESS_SERVER;
                            }
                        }
                    }
                }
            }
        }
        return InteractionResult.PASS;
    }

    public static InteractionResult tipArrow(Player entity, Level level, InteractionHand hand, BlockHitResult hitResult) {
        BlockPos pos = hitResult.getBlockPos();
        if (ConfigHelper.get(Config.fletching_table_tip_arrow) && check(entity, level, pos)) {
            ServerPlayer player = (ServerPlayer) entity;
            ItemStack mainHand = player.getMainHandItem().copy();
            if (mainHand.is(Items.ARROW)) {
                ItemStack offHand = player.getOffhandItem().copy();
                if (offHand.is(Items.POTION)) {
                    ItemStack arrow = new ItemStack(Items.TIPPED_ARROW);
                    arrow.set(DataComponents.POTION_CONTENTS, offHand.get(DataComponents.POTION_CONTENTS));
                    arrow.setCount(mainHand.getCount());
                    player.setItemInHand(InteractionHand.MAIN_HAND, arrow);
                    ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
                    bottle.setCount(1);
                    player.setItemInHand(InteractionHand.OFF_HAND, bottle);
                    player.getInventory().setChanged();
                    return InteractionResult.SUCCESS_SERVER;
                } else if (offHand.is(Items.GLOWSTONE_DUST)) {
                    ItemStack arrow = new ItemStack(Items.SPECTRAL_ARROW);
                    arrow.setCount(mainHand.getCount());
                    player.setItemInHand(InteractionHand.MAIN_HAND, arrow);
                    player.getOffhandItem().shrink(1);
                    player.getInventory().setChanged();
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
        }
        return InteractionResult.PASS;
    }

    public static InteractionResult modifyCrossbow(Player entity, Level level, InteractionHand hand, BlockHitResult hitResult) {
        BlockPos pos = hitResult.getBlockPos();
        if (check(entity, level, pos)) {
            ServerPlayer player = (ServerPlayer) entity;
            if (player.getMainHandItem().is(Items.CROSSBOW)) {
                CompoundTag barrel = player.getMainHandItem().getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
                if (player.isShiftKeyDown() && barrel.getBooleanOr("with_barrel", false)) {
                    barrel.putBoolean("with_barrel", false);
                    player.getMainHandItem().set(DataComponents.CUSTOM_DATA, CustomData.of(barrel));
                    ItemStack rod = new ItemStack(Items.LIGHTNING_ROD.waxed().unaffected());
                    rod.setCount(1);
                    player.addItem(rod);
                    player.getInventory().setChanged();
                    return InteractionResult.SUCCESS_SERVER;
                }
                if (ConfigHelper.get(Config.fletching_table_crossbow_assemble_barrel) && player.getOffhandItem().is(Items.LIGHTNING_ROD.waxed().unaffected()) && !player.isShiftKeyDown() && !barrel.getBooleanOr("with_barrel", false)) {
                    barrel.putBoolean("with_barrel", true);
                    player.getMainHandItem().set(DataComponents.CUSTOM_DATA, CustomData.of(barrel));
                    player.getOffhandItem().shrink(1);
                    player.getInventory().setChanged();
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
        }
        return InteractionResult.PASS;
    }

    public static boolean check(Player entity, Level level, BlockPos pos) {
        return entity instanceof ServerPlayer && level instanceof ServerLevel && level.getBlockState(pos).is(Blocks.FLETCHING_TABLE);
    }
}
