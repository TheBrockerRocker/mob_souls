package net.brocker.mob_souls.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.brocker.mob_souls.power.mob.*;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

public class PowerCommand {

    public static void register(com.mojang.brigadier.CommandDispatcher<net.minecraft.commands.CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("power")
                .then(Commands.argument("mob", StringArgumentType.word())
                        .executes(context -> {
                            ServerPlayer player = context.getSource().getPlayerOrException();
                            String mob = StringArgumentType.getString(context, "mob");

                            if (mob.contains("chicken")) {PlayerPowerTracker.setPower(player, new ChickenPower());}
                            else if (mob.contains("steve")) {PlayerPowerTracker.setPower(player, new StevePower());}
                            else if (mob.contains("iron_golem")) {PlayerPowerTracker.setPower(player, new IronGolemPower());}
                            else if (mob.contains("bat")) {PlayerPowerTracker.setPower(player, new BatPower());}
                            else if (mob.contains("dolphin")) {PlayerPowerTracker.setPower(player, new DolfinPower());}
                            else if (mob.contains("shulker")) {PlayerPowerTracker.setPower(player, new ShulkerPower());}
                            else if (mob.contains("villager")) {PlayerPowerTracker.setPower(player, new VillagerPower());}
                            else if (mob.contains("ravager")) {PlayerPowerTracker.setPower(player, new RavangerPower());}
                            else if (mob.contains("slime")) {PlayerPowerTracker.setPower(player, new SlimePower());}
                            else if (mob.contains("blaze")) {PlayerPowerTracker.setPower(player, new BlazePower());}
                            else if (mob.contains("phantom")) {PlayerPowerTracker.setPower(player, new PhantomPower());}
                            else if (mob.contains("cow")) {PlayerPowerTracker.setPower(player, new CowPower());}
                            else if (mob.contains("witch")) {PlayerPowerTracker.setPower(player, new WitchPower());}
                            else {context.getSource().sendFailure(net.minecraft.network.chat.Component.literal("Unknown mob: " + mob));}
                            return 1;
                        })
                )
        );
    }
}