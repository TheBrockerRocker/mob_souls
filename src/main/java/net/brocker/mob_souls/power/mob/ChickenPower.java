package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;

public class ChickenPower implements MobPower {

    public boolean onFallDamage(ServerPlayer player, float fallDistance) {
        return true;
    }

    public static void init_() {
        System.out.println("test");
    }
}
