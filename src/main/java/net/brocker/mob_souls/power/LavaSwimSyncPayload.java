package net.brocker.mob_souls.power;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record LavaSwimSyncPayload(boolean hasPower) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<LavaSwimSyncPayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("mob_souls", "lava_swim_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, LavaSwimSyncPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.BOOL, LavaSwimSyncPayload::hasPower, LavaSwimSyncPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}