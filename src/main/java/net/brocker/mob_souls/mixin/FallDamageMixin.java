package net.brocker.mob_souls.mixin;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.LaunchTracker;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class FallDamageMixin {

	@Inject(method = "causeFallDamage", at = @At("HEAD"), cancellable = true)
	private void onCauseFallDamage(double fallDistance, float damageModifier, DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
		LivingEntity self = (LivingEntity)(Object) this;
		if (self instanceof ServerPlayer player) {
			Double Y = LaunchTracker.getLaunchHeight(player);
			if (Y != null) {
				LaunchTracker.clearLaunchHeight(player);
				if (player.getY() >= Y) {
					cir.setReturnValue(false);
					cir.cancel();
				}
			}
		}
		if (self instanceof ServerPlayer player) {
			MobPower power = PlayerPowerTracker.getPower(player);
			if (power != null){
				if (power.toString().contains("Chicken")) {
					cir.setReturnValue(false);
					cir.cancel();
				} else if (power.toString().contains("Blaze") && (player.isInLava()||player.isInWater())) {
					cir.setReturnValue(false);
					cir.cancel();
				}
			}
//			if (power != null && power.onFallDamage(player, fallDistance)) {
//				mobSouls.LOGGER.info("Fall damage has been set");
//				cir.setReturnValue(false);
//				cir.cancel();
//			}
		}
	}
}