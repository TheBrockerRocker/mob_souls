package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.brocker.mob_souls.power.WolfTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.UUID;

import static java.lang.Math.floor;

public class WolfPower implements MobPower {

    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "Doggo")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "doggo");
        }
    }

    @Override
    public void onRevoke(ServerPlayer player) {
        ServerLevel level = (ServerLevel) player.level();
        for (UUID wolfId : WolfTracker.getWolves(player)){
            Entity entity = level.getEntity(wolfId);
            if (entity != null){
                entity.discard();
            }
        }
        WolfTracker.clearWolves(player);
    }

    @Override
    public void onPrimary(ServerPlayer player) {
        if (WolfTracker.getWolves(player).size() >= 9) {
            player.sendSystemMessage(Component.literal("Wolfs from ability is capped at " + WolfTracker.getWolves(player).size()+ " out of 9"), true);
        }


        if (PlayerCooldownTracker.hasCooldown(player, player.level().getGameTime(), "doggo")|| player.isCreative()){
            ServerLevel level = (ServerLevel) player.level();
            for (int i = 0; i <3; i++){
                if (WolfTracker.getWolves(player).size() >= 9) break;
                Wolf wolf = EntityTypes.WOLF.create(level, EntitySpawnReason.MOB_SUMMONED);
                if (wolf != null) {
                    wolf.setPos(player.getX() +(3* Math.random()), player.getY(), player.getZ() + (3* Math.random()));
                    wolf.tame(player);
                    wolf.setItemSlot(EquipmentSlot.BODY, new ItemStack(Items.WOLF_ARMOR));
                    level.addFreshEntity(wolf);
                    WolfTracker.addWolf(player, wolf.getUUID());
                }
            }
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 1200L, "doggo");
        } else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, player.level().getGameTime(), "overheal") /20))+ " seconds."), true);}
    }

    @Override
    public String getId() {
        return "wolf";
    }
}
