package net.brocker.mob_souls.mixin;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Entity.class)
public interface EntityAccessor {
    @Invoker("setSharedFlag")
    void invokeSetSharedFlag(int flag, boolean set);

    @Invoker("checkFallDistanceAccumulation")
    void invokeCheckFallDistanceAccumulation();
}
