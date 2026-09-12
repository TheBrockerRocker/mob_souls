package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public class BlazePower implements MobPower  {


    @Override
    public void tick(ServerPlayer player) {
        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE,40, 0, true, false));
    }



    @Override
    public void onRevoke(ServerPlayer player) {
        player.removeEffect(MobEffects.FIRE_RESISTANCE);
    }

    @Override
    public String getId() {
        return "blaze";
    }

}
