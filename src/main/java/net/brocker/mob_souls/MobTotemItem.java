package net.brocker.mob_souls;

import net.brocker.mob_souls.power.MobPower;
import net.brocker.mob_souls.power.MobPowerRegistry;
import net.brocker.mob_souls.power.PlayerPowerTracker;
import net.brocker.mob_souls.power.mob.StevePower;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class MobTotemItem extends Item {

    private final String mobId;

    public MobTotemItem(Properties properties, String mobId) {
        super(properties);
        this.mobId = mobId;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            MobPower power = MobPowerRegistry.get(mobId);
            if (power != null) {
                PlayerPowerTracker.setPower(serverPlayer, power);
                player.getItemInHand(hand).shrink(1);
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS);
            } else {PlayerPowerTracker.setPower(serverPlayer,new StevePower());}
        }
        return InteractionResult.SUCCESS;
    }

    private static final String[][] TOTEMS = {
            {"steve", "steve"},
            {"chicken", "chicken"},
            {"bat", "bat"},
            {"dolphin", "dolphin"},
            {"blaze", "blaze"},
            {"iron_golem", "iron_golem"},
            {"ravager", "ravager"},
            {"shulker", "shulker"},
            {"slime", "slime"},
            {"villager", "villager"},
            {"witch", "witch"},
            {"cow", "cow"},
            {"breeze", "breeze"},
            {"creeper", "creeper"},
            {"pufferfish", "pufferfish"},
            {"skeleton", "skeleton"},
            {"spider", "spider"},
            {"strider", "strider"},
            {"wolf", "wolf"},
            {"zombie", "zombie"},
            {"phantom", "phantom"}
    };

    public static void registerAll() {
        for (String[] entry : TOTEMS) {
            String registryName = entry[0];
            String mobId = entry[1];
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath("mob_souls", registryName));

            Item item = new MobTotemItem(new Item.Properties().setId(key), mobId);
            Registry.register(BuiltInRegistries.ITEM, key, item);
        }
    }
}
