package net.brocker.mob_souls.power;

import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class LaunchTracker {

    private static final Map<UUID, Double> launchHeights = new HashMap<>();

    public static void setLaunchHeight(ServerPlayer player, double y) {
        launchHeights.put(player.getUUID(), y);
    }

    public static Double getLaunchHeight(ServerPlayer player) {
        return launchHeights.get(player.getUUID());
    }

    public static void clearLaunchHeight(ServerPlayer player) {
        launchHeights.remove(player.getUUID());
    }
}
