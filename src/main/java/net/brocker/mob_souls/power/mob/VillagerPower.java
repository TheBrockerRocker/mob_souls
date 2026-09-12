package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class VillagerPower implements MobPower {
public void tick(ServerPlayer player) {
        player.addEffect(new MobEffectInstance(MobEffects.LUCK, 100, 0,  true, false));
        player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 100, 1,  true, false));
    }

    @Override
    public void onRevoke(ServerPlayer player) {
        player.removeEffect(MobEffects.LUCK);
        player.removeEffect(MobEffects.HERO_OF_THE_VILLAGE);
    }

    @Override
    public String getId() {
        return "villager";
    }
}
