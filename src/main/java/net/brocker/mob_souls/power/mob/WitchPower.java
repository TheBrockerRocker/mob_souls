package net.brocker.mob_souls.power.mob;

import net.brocker.mob_souls.mobSouls;
import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.PlayerCooldownTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import static java.lang.Math.floor;

public class WitchPower implements MobPower {
    @Override
    public void onGrant(ServerPlayer player) {
        if (!PlayerCooldownTracker.hasTypeCooldown(player, "buff")) {
            PlayerCooldownTracker.setCooldown(player, player.level().getGameTime(), 0L, "buff");
        }
    }


    @Override
    public void onPrimary(ServerPlayer player) {
        Long time = player.level().getGameTime();
        int Effect = (int) Math.floor(Math.random()*19);
        if (PlayerCooldownTracker.hasCooldown(player, time, "buff") || player.isCreative()) {
            mobSouls.LOGGER.info(String.valueOf(Effect));
            switch (Effect) {
                case 0: {
                    player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 6000, 0, true, false));
                    break;
                }
                case 1: {
                    player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 6000, 0, true, false));
                    break;
                }
                case 2: {
                    player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 6000, 0, true, false));
                    break;
                }
                case 3: {
                    player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0, true, false));
                    break;
                }
                case 4: {
                    player.addEffect(new MobEffectInstance(MobEffects.HASTE, 6000, 0, true, false));
                    break;
                }
                case 5: {
                    player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 6000, 0, true, false));
                    break;
                }
                case 6: {
                    player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 6000, 0, true, false));
                    break;
                }
                case 7: {
                    player.addEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 6000, 0, true, false));
                    break;
                }
                case 8: {
                    player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 6000, 0, true, false));
                    break;
                }
                case 9: {
                    player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 6000, 0, true, false));
                    break;
                }
                case 10: {
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 6000, 0, true, false));
                    break;
                }
                case 11: {
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 6000, 0, true, false));
                    break;
                }
                case 12: {
                    player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 6000, 0, true, false));
                    break;
                }
                case 13: {
                    player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 6000, 0, true, false));
                    break;
                }
                case 14: {
                    player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 6000, 0, true, false));
                    break;
                }
                case 15: {
                    player.addEffect(new MobEffectInstance(MobEffects.LUCK, 6000, 0, true, false));
                    break;
                }
                case 16: {
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 6000, 0, true, false));
                    break;
                }
                case 17: {
                    player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 6000, 0, true, false));
                    break;
                }
                case 18: {
                    player.addEffect(new MobEffectInstance(MobEffects.WEAVING, 6000, 0, true, false));
                    break;
                }

            }
            PlayerCooldownTracker.setCooldown(player, time, 12000L, "buff");
        }else {player.sendSystemMessage(Component.literal("cooldown: " + (int)(floor((double) PlayerCooldownTracker.getCooldown(player, time, "buff") /20))+ " seconds."), true);}
    }

    @Override
    public String getId() {
        return "witch";
    }
}
