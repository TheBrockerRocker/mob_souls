package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import static java.lang.Math.floor;

public class IronGolemPower implements MobPower {
    @Override
    public void onPrimary(ServerPlayer player) {
        Long time = player.level().getGameTime();
        if (PlayerCooldownTracker.hasCooldown(player, time, "shield")){
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 600, 3, true, false));
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.IRON_GOLEM_REPAIR, SoundSource.PLAYERS, 2.0f, 0.5f);
            PlayerCooldownTracker.setCooldown(player, time, 12000L, "shield");
        }else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "shield") /20))+ " seconds."), true);}
    }

    @Override
    public void onRevoke(ServerPlayer player) {
        player.removeEffect(MobEffects.RESISTANCE);
    }

    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "shield")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "shield");
        }
    }

    @Override
    public String getId() {
        return "iron_golem";
    }
}
