package org.multicoder.nec3.init;

import com.mojang.serialization.Codec;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.multicoder.nec3.NEC3;

import java.util.function.Supplier;

public class NEC3DataAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, NEC3.MODID);

    public static final Supplier<AttachmentType<Float>> PLAYER_ACCOUNT = ATTACHMENTS.register("account", () -> AttachmentType.builder(() -> 0.0F).serialize(Codec.FLOAT.fieldOf("balance")).build());
}
