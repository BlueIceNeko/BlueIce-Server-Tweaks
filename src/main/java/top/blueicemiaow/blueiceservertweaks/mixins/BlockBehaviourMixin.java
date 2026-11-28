package top.blueicemiaow.blueiceservertweaks.mixins;

import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BlockBehaviour.class)
public interface BlockBehaviourMixin {
    @Accessor("friction")
    @Mutable
    void setFriction(float friction);
}
