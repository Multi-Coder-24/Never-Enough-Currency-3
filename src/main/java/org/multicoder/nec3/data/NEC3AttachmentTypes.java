package org.multicoder.nec3.data;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.util.Identifier;
import org.multicoder.nec3.NEC3;

public class NEC3AttachmentTypes {
    public static final AttachmentType<NEC3Account> ACCOUNT_TYPE = AttachmentRegistry.<NEC3Account>create(Identifier.of(NEC3.MOD_ID,"account"), builder -> builder.initializer(() -> NEC3Account.DEFAULT).persistent(NEC3Account.CODEC).syncWith(NEC3Account.PACKET_CODEC, AttachmentSyncPredicate.all()));
}
