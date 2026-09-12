package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.mixin.EntityAccessor;
import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

import static java.lang.Math.floor;

public class PhantomPower implements MobPower {

    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "rocket")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "rocket");
        }
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "lift")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "lift");
        }
    }

    @Override
    public void onRevoke(ServerPlayer player) {
        ((EntityAccessor) player).invokeSetSharedFlag(7, false);
    }

    @Override
    public void onPrimary(ServerPlayer player) {
        Long time = player.level().getGameTime();
        Vec3 look = player.getLookAngle();
        double boost = 2;
        if (PlayerCooldownTracker.hasCooldown(player,time, "rocket") || player.isCreative()) {
            player.setDeltaMovement(player.getKnownMovement().add(look.scale(boost)));
            player.hurtMarked = true;
            PlayerCooldownTracker.setCooldown(player, time, 6000L, "rocket");
        }else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "rocket") /20))+ " seconds."), true);}
    }

    @Override
    public void onSecondary(ServerPlayer player) {
        boolean isFlying = player.isFallFlying();
        ((EntityAccessor) player).invokeSetSharedFlag(7, !isFlying);
        if (PlayerCooldownTracker.hasCooldown(player, player.level().getGameTime(), "lift")) {
            player.setDeltaMovement(player.getKnownMovement().add(player.getLookAngle().scale(1.1)));
            player.hurtMarked = true;
            PlayerCooldownTracker.setCooldown(player,  player.level().getGameTime(), 300L, "lift");
        }

    }

    @Override
    public String getId() {
        return "phantom";
    }
}
