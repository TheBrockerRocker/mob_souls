package net.brocker.mob_souls.mixin;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.brocker.mob_souls.power.mob.BlazePower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class BlazeSwimMixin {



    @Inject(method = "isInLava", at = @At("RETURN"), cancellable = true)
    private void fakeNotInLava(CallbackInfoReturnable<Boolean> cir) {
        Entity self = (Entity)(Object) this;
        if (cir.getReturnValue() && self instanceof ServerPlayer player && hasLavaSwimPower(player)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isInWater", at = @At("RETURN"), cancellable = true)
    private void fakeInWater(CallbackInfoReturnable<Boolean> cir) {
        Entity self = (Entity)(Object) this;
        if (!cir.getReturnValue() && self instanceof ServerPlayer player
                && player.level().getFluidState(player.blockPosition()).is(FluidTags.LAVA)
                && hasLavaSwimPower(player)) {
            cir.setReturnValue(true);
        }
    }

    private boolean hasLavaSwimPower(ServerPlayer player) {
        MobPower power = PlayerPowerTracker.getPower(player);
        return power instanceof BlazePower;
    }
}