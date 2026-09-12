package net.brocker.mob_souls;

import com.mojang.serialization.Codec;
import net.brocker.mob_souls.power.MobPower;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;

public class MobPowerId {
    public static final AttachmentType<String> POWER_ID = AttachmentRegistry.create(
            Identifier.fromNamespaceAndPath("mob_souls", "power_id"),
            builder -> builder.persistent(Codec.STRING).initializer(() -> "steve")
    );

    public static void init_() {};
}
