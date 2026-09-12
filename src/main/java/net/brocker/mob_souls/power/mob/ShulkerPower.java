package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static java.lang.Math.floor;

public class ShulkerPower implements MobPower {
    private final Map<UUID, Integer> SHOTS = new HashMap<>();

    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "shield")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "shield");
        }
        if (!SHOTS.containsKey(player.getUUID())) {
            SHOTS.put(player.getUUID(), 0);
        }
    }

    @Override
    public void onPrimary(ServerPlayer player) {
        long time = player.level().getGameTime();
        if (PlayerCooldownTracker.hasCooldown(player, time, "float") || player.isCreative()) {
            if (!SHOTS.containsKey(player.getUUID())) {
                SHOTS.put(player.getUUID(), 10);
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SHULKER_BOX_CLOSE, SoundSource.PLAYERS);
            } else if (SHOTS.get(player.getUUID()) != 10) {
                SHOTS.put(player.getUUID(), 10);
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SHULKER_BOX_CLOSE, SoundSource.PLAYERS);
            }
            if (!player.isCreative()) {
                PlayerCooldownTracker.setCooldown(player, time, 2400L, "float");
            }
        } else {
            player.sendSystemMessage(Component.literal("cooldown: " + (int) (floor((double) PlayerCooldownTracker.getCooldown(player, time, "float") / 20)) + " seconds."), true);
        }
    }

    @Override
    public void onArrowHit(ServerPlayer player, LivingEntity entity) {
        if (SHOTS.containsKey(player.getUUID())) {
            if (SHOTS.get(player.getUUID()) > 0) {
                SHOTS.put(player.getUUID(), SHOTS.get(player.getUUID()) - 1);
                entity.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 40, 3));
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SHULKER_BULLET_HIT, SoundSource.PLAYERS);
                player.sendSystemMessage(Component.literal("Shots left: " + SHOTS.get(player.getUUID())), true);
            }
        }
    }

    @Override
    public String getId() {
        return "shulker";
    }
}

