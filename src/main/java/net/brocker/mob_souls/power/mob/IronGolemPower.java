package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class IronGolemPower implements MobPower {
    @Override
    public void tick(ServerPlayer player) {
        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 100, 0,true, false));
    }

    @Override
    public void onRevoke(ServerPlayer player) {
        player.removeEffect(MobEffects.RESISTANCE);
    }
}
