package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

public class PufferfishPower implements MobPower {

    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "fish")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "fish");
        }
    }

    @Override
    public void onAttack(ServerPlayer player, LivingEntity target) {
        boolean succes = Math.random() >= 0.5;
        Long time = player.level().getGameTime();
        if (PlayerCooldownTracker.hasCooldown(player, time, "fish")){
            if (succes){
                target.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0, true, true));
                PlayerCooldownTracker.setCooldown(player, time, 40L, "fish");
            }
        }
    }

    @Override
    public String getId() {
        return "pufferfish";
    }
}
