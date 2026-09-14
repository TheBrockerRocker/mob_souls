package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

import static java.lang.Math.floor;

public class SkeletonPower implements MobPower {
    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "bone"))
            {PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "bone");}
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "dart"))
            {PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "dart");}
    }

    @Override
    public void onAttack(ServerPlayer player, LivingEntity target) {
        Long time = player.level().getGameTime();
        int Effect = (int) Math.floor(Math.random()*16);
        if (PlayerCooldownTracker.hasCooldown(player, time, "bone") || player.isCreative()) {
            switch (Effect) {
                case 0 -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0, true, false));
                case 1 -> target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, true, false));
                case 2 -> target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 0, true, false));
                case 3 -> target.addEffect(new MobEffectInstance(MobEffects.HUNGER, 40, 0, true, false));
                case 4 -> target.addEffect(new MobEffectInstance(MobEffects.INFESTED, 40, 0, true, false));
                case 5 -> target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 40, 0, true, false));
                case 6 -> target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 40, 0, true, false));
                case 7 -> target.addEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 40, 0, true, false));
                case 8 -> target.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 40, 0, true, false));
                case 9 -> target.addEffect(new MobEffectInstance(MobEffects.OOZING, 40, 0, true, false));
                case 10 -> target.addEffect(new MobEffectInstance(MobEffects.INSTANT_DAMAGE, 40, 0, true, false));
                case 11 -> target.addEffect(new MobEffectInstance(MobEffects.UNLUCK, 40, 0, true, false));
                case 12 -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, 0, true, false));
                case 13 -> target.addEffect(new MobEffectInstance(MobEffects.WIND_CHARGED, 40, 0, true, false));
                case 14 -> target.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 0, true, false));
                case 15 -> target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 0, true, false));
            }
            PlayerCooldownTracker.setCooldown(player, time, 20L, "bone");
        }else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "bone") /20))+ " seconds."), true);}
    }

    @Override
    public void onArrowHit(ServerPlayer player, LivingEntity target) {
        Long time = player.level().getGameTime();
        int Effect = (int) Math.floor(Math.random()*15);
        if (PlayerCooldownTracker.hasCooldown(player, time, "dart") || player.isCreative()) {
            switch (Effect) {
                case 0 -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 30, 0, true, false));
                case 1 -> target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, true, false));
                case 2 -> target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 30, 0, true, false));
                case 3 -> target.addEffect(new MobEffectInstance(MobEffects.HUNGER, 30, 0, true, false));
                case 4 -> target.addEffect(new MobEffectInstance(MobEffects.INFESTED, 30, 0, true, false));
                case 5 -> target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 30, 0, true, false));
                case 6 -> target.addEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 30, 0, true, false));
                case 7 -> target.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 30, 0, true, false));
                case 8 -> target.addEffect(new MobEffectInstance(MobEffects.OOZING, 30, 0, true, false));
                case 9 -> target.addEffect(new MobEffectInstance(MobEffects.INSTANT_DAMAGE, 30, 0, true, false));
                case 10 -> target.addEffect(new MobEffectInstance(MobEffects.UNLUCK, 30, 0, true, false));
                case 11 -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 30, 0, true, false));
                case 12 -> target.addEffect(new MobEffectInstance(MobEffects.WIND_CHARGED, 30, 0, true, false));
                case 13 -> target.addEffect(new MobEffectInstance(MobEffects.WITHER, 30, 0, true, false));
                case 14 -> target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 30, 0, true, false));
            }
            PlayerCooldownTracker.setCooldown(player, time, 80L, "dart");
        }else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "dart") /20))+ " seconds."), true);}
    }

    @Override
    public String getId() {
        return "skeleton";
    }
}
