package net.brocker.mob_souls.power;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.mob.BlazePower;
import net.brocker.mob_souls.power.mob.SpiderPower;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.spider.Spider;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static net.brocker.mob_souls.MobPowerId.POWER_ID;

public class PlayerPowerTracker {

    public static void setPower(ServerPlayer player, MobPower newPower) {
        MobPower oldPower = getPower(player);
        if (oldPower != null) {
            oldPower.onRevoke(player);
            boolean isBlaze = newPower instanceof BlazePower;
            boolean isSpider = newPower instanceof SpiderPower;
            ServerPlayNetworking.send(player, new PowerSyncPayload(isBlaze, isSpider));
        }
        player.setAttached(POWER_ID, newPower.getId());
        newPower.onGrant(player);
        boolean isBlaze = newPower instanceof BlazePower;
        boolean isSpider = newPower instanceof SpiderPower;
        ServerPlayNetworking.send(player, new PowerSyncPayload(isBlaze, isSpider));
    }

    public static MobPower getPower(ServerPlayer player) {
        String id = player.getAttachedOrElse(POWER_ID, "steve");
        return MobPowerRegistry.get(id);
    }

    public static void clearPower(ServerPlayer player) {player.setAttached(POWER_ID, "steve");
    }
}
