package net.brocker.mob_souls.mixin;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.ClientPowerState;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.brocker.mob_souls.power.mob.SpiderPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class SpiderClimbMixin {

    @Inject(method = "onClimbable", at = @At("RETURN"), cancellable = true)
    private void allowSpiderClimb(CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (cir.getReturnValue()) return;

        boolean hasSpider = self.level().isClientSide()
                ? ClientPowerState.HasAntiCobwebPower
                : (self instanceof ServerPlayer sp && PlayerPowerTracker.getPower(sp) instanceof SpiderPower);

        if (hasSpider && self.horizontalCollision) {
            cir.setReturnValue(true);
        }
    }
}
