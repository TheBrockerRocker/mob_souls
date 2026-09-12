package net.brocker.mob_souls.mixin;

import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.brocker.mob_souls.power.mob.PhantomPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class PhantomGlideMixin {

    @Inject(method = "updateFallFlying", at = @At("HEAD"), cancellable = true)
    private void skipVanillaGlideUpkeep(CallbackInfo ci) {
        Object self = this;
        if (self instanceof ServerPlayer player && PlayerPowerTracker.getPower(player) instanceof PhantomPower) {
            ((EntityAccessor) player).invokeCheckFallDistanceAccumulation();
            ci.cancel();
        }
    }
}
