package net.brocker.mob_souls.power;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record PowerSyncPayload(boolean hasLavaSwim,boolean HasAntiCobweb) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<PowerSyncPayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("mob_souls", "power_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PowerSyncPayload> CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.BOOL, PowerSyncPayload::hasLavaSwim,
                    ByteBufCodecs.BOOL, PowerSyncPayload::HasAntiCobweb,
                    PowerSyncPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
