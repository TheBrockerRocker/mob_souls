package net.brocker.mob_souls.power;

import net.brocker.mob_souls.mobSouls;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;

public class PlayerCooldownTracker {
    private  static final Map<Long, Long> COOLDOWN = new HashMap<>();
    static boolean firstTrigger = true;

    private static long generateKey(ServerPlayer player, String word) {
        return player.getUUID().getMostSignificantBits() * word.hashCode() + player.getUUID().getLeastSignificantBits();
    }

    public static Long getCooldown(ServerPlayer player, Long ticks, String word) {
        long key = generateKey(player, word);
        return COOLDOWN.get(key)-ticks;
    }

    public static boolean hasCooldown(ServerPlayer player, Long ticks, String word) {
        long key = generateKey(player, word);
        Long value = COOLDOWN.get(key);
        if (!COOLDOWN.containsKey(key)) {
            firstTrigger = false;
            return true;
        }
        if (ticks > value || value == null) {
            return true;
        }
        else return false;
    }
    public static void setCooldown(ServerPlayer player, long time, long ticks, String word) {
        mobSouls.LOGGER.info("cooldown tracker");
        long key = generateKey(player, word);
        COOLDOWN.put(key, time+ticks);
    }

    public static boolean hasTypeCooldown(ServerPlayer player, String word) {
        long key = generateKey(player, word);
        return COOLDOWN.containsKey(key);
    }
}
