package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class DolfinPower implements MobPower {

    @Override
    public void tick(ServerPlayer player) {
        player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 100, 1,true, false));
        player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 100, 0,true, false));
    }

    @Override
    public void onRevoke(ServerPlayer player) {
        player.removeEffect(MobEffects.DOLPHINS_GRACE);
        player.removeEffect(MobEffects.WATER_BREATHING);
    }

    @Override
    public String getId() {
        return "dolphin";
    }
}
