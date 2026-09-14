package net.brocker.mob_souls.power;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record MountAbilityPayload() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<MountAbilityPayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("mob_souls","mount_ability"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MountAbilityPayload> CODEC =
            StreamCodec.unit(new MountAbilityPayload());
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
