package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;

public class CowPower implements MobPower {
    @Override
    public void tick(ServerPlayer player) {
        player.removeEffect(MobEffects.BLINDNESS);
        player.removeEffect(MobEffects.POISON);
        player.removeEffect(MobEffects.SLOWNESS);
        player.removeEffect(MobEffects.HUNGER);
        player.removeEffect(MobEffects.INFESTED);
        player.removeEffect(MobEffects.GLOWING);
        player.removeEffect(MobEffects.LEVITATION);
        player.removeEffect(MobEffects.MINING_FATIGUE);
        player.removeEffect(MobEffects.NAUSEA);
        player.removeEffect(MobEffects.OOZING);
        player.removeEffect(MobEffects.INSTANT_DAMAGE);
        player.removeEffect(MobEffects.UNLUCK);
        player.removeEffect(MobEffects.WEAKNESS);
        player.removeEffect(MobEffects.WIND_CHARGED);
        player.removeEffect(MobEffects.WITHER);
        player.removeEffect(MobEffects.DARKNESS);
    }

    @Override
    public String getId() {
        return "cow";
    }
}
