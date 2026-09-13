package net.brocker.mob_souls;

import com.mojang.blaze3d.platform.InputConstants;
import net.brocker.mob_souls.power.ClientPowerState;
import net.brocker.mob_souls.power.PowerSyncPayload;
import net.brocker.mob_souls.power.PrimaryAbilityPayload;
import net.brocker.mob_souls.power.SecondaryAbilityPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class mobSoulsClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("mob_souls", "abilities")
    );

    private static KeyMapping primaryKey;
    private static KeyMapping secondaryKey;

    @Override
    public void onInitializeClient() {
        primaryKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.mob_souls.primary",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                CATEGORY
        ));

        secondaryKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.mob_souls.secondary",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (primaryKey.consumeClick()) {
                ClientPlayNetworking.send(new PrimaryAbilityPayload());
            }
            while (secondaryKey.consumeClick()) {
                ClientPlayNetworking.send(new SecondaryAbilityPayload());
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(PowerSyncPayload.TYPE, (payload, context) -> {
            ClientPowerState.hasLavaSwimPower = payload.hasLavaSwim();
            ClientPowerState.HasAntiCobwebPower = payload.HasAntiCobweb();
        });
    }
}
