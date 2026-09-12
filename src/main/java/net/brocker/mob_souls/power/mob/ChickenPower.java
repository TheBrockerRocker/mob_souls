package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.minecraft.server.level.ServerPlayer;

public class ChickenPower implements MobPower {

    public boolean onFallDamage(ServerPlayer player, float fallDistance) {
        return true;
    }

    @Override
    public String getId() {
        return "chicken";
    }
}
