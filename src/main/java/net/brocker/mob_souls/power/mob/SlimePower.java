package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.LaunchTracker;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

import static java.lang.Math.floor;

public class SlimePower implements MobPower {
    private static final double LAUNCH_VELOCITY = 1.4;

    @Override
    public void onGrant(ServerPlayer player) {
        PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "bounce");
    }
    @Override
    public void onRevoke(ServerPlayer player) {
        PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "bounce");
    }

    @Override
    public void onPrimary(ServerPlayer player) {
        if (PlayerCooldownTracker.hasCooldown(player, player.level().getGameTime(), "bounce") || player.isCreative()) {
            LaunchTracker.setLaunchHeight(player, player.getY());
            player.setDeltaMovement(player.getDeltaMovement().x, LAUNCH_VELOCITY, player.getDeltaMovement().z);
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SLIME_JUMP, SoundSource.PLAYERS);
            player.hurtMarked = true;
            if(!player.isCreative()){PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 200L, "bounce");}
        } else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, player.level().getGameTime(), "bounce") /20))+ " seconds."), true);}
    }
}
