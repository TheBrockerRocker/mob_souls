package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import static net.brocker.mob_souls.mobSouls.LOGGER;
import static net.brocker.mob_souls.mobSouls.raycastForEntity;

public class StriderPower implements MobPower {
    @Override
    public void onGrant(ServerPlayer player) {
        if (PlayerCooldownTracker.hasTypeCooldown(player, "cobble"))
            {PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "cobble");}
    }

    @Override
    public void onPrimary(ServerPlayer player) {
        Long time = player.level().getGameTime();
        if (PlayerCooldownTracker.hasCooldown(player, time, "cobble")) {
            player.addItem(new ItemStack(Items.BASALT));
            PlayerCooldownTracker.setCooldown(player, time, 4L, "cobble");
        }
    }

    @Override
    public String getId() {
        return "strider";
    }
}
