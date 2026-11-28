package top.blueicemiaow.blueiceservertweaks.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.BrittleIceBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;

@Mixin(BrittleIceBlock.class)
public abstract class BrittleIceBlockMixin {
    @WrapOperation(
            method = "stepOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/BrittleIceBlock;shouldEntityIncreaseCracking(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/BlockPos;Lnet/minecraft/server/level/ServerLevel;)Z"
            )
    )
    private boolean stepOn(BrittleIceBlock instance, Entity entity, BlockPos pos, ServerLevel level, Operation<Boolean> original) {
        return !ConfigHelper.get(Config.prevent_brittle_ice_break) && original.call(instance, entity, pos, level);
    }
}
