package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import static java.lang.Math.floor;

public class RavangerPower implements MobPower {

    public void onPrimary(ServerPlayer player) {
        Long time = player.level().getGameTime();
        if (PlayerCooldownTracker.hasCooldown(player, time, "overheal") || player.isCreative()) {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION,12200, 9, true, false));
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.RAVAGER_ROAR, SoundSource.PLAYERS, 1.0F, 1.0F);
            if (!player.isCreative()){PlayerCooldownTracker.setCooldown(player, time, 12000L, "overheal");}
        } else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "overheal") /20))+ " seconds."), true);}
    }

    public void onRevoke(ServerPlayer player) {
        player.removeEffect(MobEffects.ABSORPTION);
    }
    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "shield")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "shield");
        }
    }

    @Override
    public String getId() {
        return "ravager";
    }
}
