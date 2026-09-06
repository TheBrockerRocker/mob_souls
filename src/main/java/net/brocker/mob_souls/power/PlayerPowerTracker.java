package net.brocker.mob_souls.power;

import net.brocker.mob_souls.mobSouls;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerPowerTracker {
    private static final Map<UUID, MobPower> powers = new HashMap<>();

    public static void setPower(ServerPlayer player, MobPower newPower) {
        MobPower oldPower = powers.get(player.getUUID());
        if (oldPower != null) {
            oldPower.onRevoke(player);
        }
        powers.put(player.getUUID(), newPower);
        if (newPower != null) {
            newPower.onGrant(player);
        }
    }

    public static MobPower getPower(ServerPlayer player) {
        return powers.get(player.getUUID());
    }

    public static void clearPower(ServerPlayer player) {
        powers.remove(player.getUUID());
    }
}
