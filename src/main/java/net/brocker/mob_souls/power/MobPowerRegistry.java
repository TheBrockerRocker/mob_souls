package net.brocker.mob_souls.power;

import net.brocker.mob_souls.power.mob.*;

import java.util.HashMap;
import java.util.Map;

public class MobPowerRegistry {

    private static final Map<String, MobPower> POWERS = new HashMap<>();

    static {
        POWERS.put("steve", new StevePower());
        POWERS.put("chicken", new ChickenPower());
        POWERS.put("bat", new BatPower());
        POWERS.put("iron_golem", new IronGolemPower());
        POWERS.put("ravager", new RavangerPower());
        POWERS.put("dolphin", new DolfinPower());
        POWERS.put("blaze", new BlazePower());
        POWERS.put("shulker", new ShulkerPower());
        POWERS.put("slime", new SlimePower());
        POWERS.put("villager", new VillagerPower());
        POWERS.put("phantom", new PhantomPower());
        POWERS.put("cow", new CowPower());
        POWERS.put("witch", new WitchPower());
        POWERS.put("wolf", new WolfPower());
        POWERS.put("spider", new SpiderPower());
        POWERS.put("pufferfish", new PufferfishPower());
        POWERS.put("skeleton", new SkeletonPower());
        POWERS.put("strider", new StriderPower());
    }

    public static MobPower get(String mobId) {
        return POWERS.get(mobId);
    }
}