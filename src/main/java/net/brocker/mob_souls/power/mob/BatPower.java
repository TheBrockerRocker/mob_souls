package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;

import static java.lang.Math.floor;

public class BatPower implements MobPower {

    public void onGrant(ServerPlayer player) {
        if (PlayerCooldownTracker.hasTypeCooldown(player, "vampire")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "vampire");
        }
    }

    @Override
    public void onAttack(ServerPlayer player, LivingEntity target) {
        long time = player.level().getGameTime();
        if (PlayerCooldownTracker.hasCooldown(player, time, "vampire")){
            if (player.getHealth() < player.getMaxHealth()) {
                mobSouls.LOGGER.info("healed");
                player.heal(2);
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BAT_HURT, SoundSource.PLAYERS);
                PlayerCooldownTracker.setCooldown(player, time , 200L,  "vampire");
            } else {player.sendSystemMessage(Component.literal("Max Hp"), true);}
        }else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "vampire") /20))+ " seconds."), true);}
    }

    @Override
    public String getId() {
        return "bat";
    }
}
