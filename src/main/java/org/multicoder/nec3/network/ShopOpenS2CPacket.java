package org.multicoder.nec3.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import org.multicoder.nec3.NEC3;
import org.multicoder.nec3.screen.ShopScreen;
import org.multicoder.nec3.shop.NEC3ServerShop;

public record ShopOpenS2CPacket(NEC3ServerShop shop) implements CustomPacketPayload {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(NEC3.MODID,"shop_open_s2c");
    public static final Type<ShopOpenS2CPacket> TYPE = new Type<>(ID);
    public static final StreamCodec<RegistryFriendlyByteBuf,ShopOpenS2CPacket> STREAM_CODEC = StreamCodec.composite(
            NEC3ServerShop.STREAM_CODEC,ShopOpenS2CPacket::shop,
            ShopOpenS2CPacket::new
    );
    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @OnlyIn(Dist.CLIENT)
    public static void HandlePayload(ShopOpenS2CPacket packet, IPayloadContext ignored){
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(new ShopScreen(packet.shop()));
    }
}
