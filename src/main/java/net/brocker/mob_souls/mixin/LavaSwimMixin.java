package net.brocker.mob_souls.mixin;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.ClientPowerState;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.brocker.mob_souls.power.mob.BlazePower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LavaSwimMixin {

    @Shadow
    protected abstract void travelInWater(Vec3 input, double gravity, boolean falling, double oldY);
    @Shadow protected abstract double getEffectiveGravity();

    @Shadow
    public abstract boolean isVisuallySwimming();

    @Inject(method = "travelInFluid", at = @At("HEAD"), cancellable = true)
    private void onTravelInFluid(Vec3 input, CallbackInfo ci) {
        Entity self = (Entity)(Object) this;
        if (self instanceof Player player) {
            boolean hasLavaSwim = player.level().isClientSide()
                    ? ClientPowerState.hasLavaSwimPower
                    : (player instanceof ServerPlayer sp && PlayerPowerTracker.getPower(sp) instanceof BlazePower);

            if (hasLavaSwim && player.level().getFluidState(player.blockPosition()).is(FluidTags.LAVA)) {
                boolean isFalling = player.getDeltaMovement().y <= 0.0;
                double oldY = player.getY();
                this.travelInWater(input, this.getEffectiveGravity() * 2, isFalling, oldY);
                ci.cancel();
            }
        }
    }
}