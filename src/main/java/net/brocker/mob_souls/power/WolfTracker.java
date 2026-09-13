package net.brocker.mob_souls.power;

import net.minecraft.server.level.ServerPlayer;

import java.util.*;

public class WolfTracker {
    private static final Map<UUID, List<UUID>> spawnedWolves = new HashMap<>();

    public static List<UUID> getWolves(ServerPlayer player){
        return spawnedWolves.computeIfAbsent(player.getUUID(), id -> new ArrayList<>());
    }

    public static void addWolf(ServerPlayer player, UUID wolfId) {
        getWolves(player).add(wolfId);
    }

    public static void clearWolves(ServerPlayer player) {
        spawnedWolves.remove(player.getUUID());
    }
}
