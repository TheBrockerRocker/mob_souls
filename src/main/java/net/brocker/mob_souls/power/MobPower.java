package net.brocker.mob_souls.power;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

public interface MobPower {
    default void onGrant(ServerPlayer player) {

    }

    default void onRevoke(ServerPlayer player) {
    }

    default void tick(ServerPlayer player) {

    }

    default void onPrimary(ServerPlayer player) {

    }

    default void onSecondary(ServerPlayer player) {

    }

    default void  onAttack(ServerPlayer player, LivingEntity target) {

    }

    default boolean onFallDamage(ServerPlayer player, double fallDistance) {

        return true;
    }

    default int getCooldownTicks(String ablityId) {


        return 0;
    }

    default void onArrowHit(ServerPlayer player, LivingEntity entity) {

    };

    String getId();
}
