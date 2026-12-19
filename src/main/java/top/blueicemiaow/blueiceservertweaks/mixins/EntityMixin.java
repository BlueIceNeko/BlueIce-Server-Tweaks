package top.blueicemiaow.blueiceservertweaks.mixins;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.Cushion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import top.blueicemiaow.blueiceservertweaks.api.Config;
import top.blueicemiaow.blueiceservertweaks.tools.ConfigHelper;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @WrapMethod(method = "dampensVibrations")
    private boolean dampensVibrations(Operation<Boolean> original) {
        return ConfigHelper.get(Config.prevent_cushion_produce_vibration) && (Object) this instanceof Cushion || original.call();
    }

    @WrapOperation(
            method = "startRiding(Lnet/minecraft/world/entity/Entity;ZZ)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/Holder;Lnet/minecraft/world/phys/Vec3;)V"
            )
    )
    private void startRiding(Level level, Entity sourceEntity, Holder<GameEvent> event, Vec3 pos, Operation<Void> original, @Local(name = "entityToRide", argsOnly = true) Entity entityToRide) {
        if (!ConfigHelper.get(Config.prevent_cushion_produce_vibration) && entityToRide instanceof Cushion) {
            original.call(level, sourceEntity, event, pos);
        }
    }

    @WrapOperation(
            method = "removeVehicle",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/Holder;Lnet/minecraft/world/phys/Vec3;)V"
            )
    )
    private void removeVehicle(Level level, Entity sourceEntity, Holder<GameEvent> event, Vec3 pos, Operation<Void> original, @Local(name = "oldVehicle") Entity oldVehicle) {
        if (!ConfigHelper.get(Config.prevent_cushion_produce_vibration) && oldVehicle instanceof Cushion) {
            original.call(level, sourceEntity, event, pos);
        }
    }
}
