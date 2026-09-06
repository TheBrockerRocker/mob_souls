package net.brocker.mob_souls.power;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SecondaryAbilityPayload() implements CustomPacketPayload {
    public static final Type<SecondaryAbilityPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("mob_souls", "secondary_ability"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SecondaryAbilityPayload> CODEC =
            StreamCodec.unit(new SecondaryAbilityPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}