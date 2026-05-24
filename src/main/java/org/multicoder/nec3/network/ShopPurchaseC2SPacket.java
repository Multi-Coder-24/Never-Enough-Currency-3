package org.multicoder.nec3.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import org.multicoder.nec3.NEC3;
import org.multicoder.nec3.init.NEC3DataAttachments;
import org.multicoder.nec3.shop.ShopItem;
import org.multicoder.nec3.shop.ShopTimer;
import org.multicoder.nec3.util.Formatting;

public record ShopPurchaseC2SPacket(int Index) implements CustomPacketPayload {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(NEC3.MODID, "purchase_packet");
    public static final StreamCodec<FriendlyByteBuf, ShopPurchaseC2SPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, ShopPurchaseC2SPacket::Index,
            ShopPurchaseC2SPacket::new
    );
    public static final Type<ShopPurchaseC2SPacket> TYPE = new Type<>(ID);

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }


    public static void HandlePacket(ShopPurchaseC2SPacket packet, IPayloadContext context){
        ServerPlayer player = (ServerPlayer) context.player();
        int Index = packet.Index();
        ShopItem Item = ShopTimer.INSTANCE.STOCK.get(Index);
        float Price = Item.Price;
        float Balance = player.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        if(Balance > Price){
            player.sendSystemMessage(Component.translatable("text.nec3.purchase_successful",Item.Product.getDisplayName(), Formatting.ApplyProduct(Item.Price)));
            Balance -= Price;
            player.setData(NEC3DataAttachments.PLAYER_ACCOUNT,Balance);
            player.addItem(Item.Product.copy());
        }
        else{
            player.sendSystemMessage(Component.translatable("text.nec3.purchase_failed",Item.Product.getDisplayName(),Formatting.ApplyProduct(Item.Price)));
        }
    }

}
