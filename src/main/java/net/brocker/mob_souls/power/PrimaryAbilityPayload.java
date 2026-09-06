package net.brocker.mob_souls.power;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record PrimaryAbilityPayload() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<PrimaryAbilityPayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("mob_souls", "primary_ability"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PrimaryAbilityPayload> CODEC =
            StreamCodec.unit(new PrimaryAbilityPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}