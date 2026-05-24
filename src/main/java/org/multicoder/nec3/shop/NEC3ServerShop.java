package org.multicoder.nec3.shop;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import org.multicoder.nec3.config.NEC3Config;

import java.util.ArrayList;
import java.util.List;


public class NEC3ServerShop {
    public static final StreamCodec<RegistryFriendlyByteBuf,NEC3ServerShop> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.fromCodecWithRegistries(Codec.list(ShopItem.CODEC)),NEC3ServerShop::STOCK,
            NEC3ServerShop::new
    );
    public List<ShopItem> STOCK;

    public List<ShopItem> STOCK(){
        return STOCK;
    }

    public NEC3ServerShop(List<ShopItem> stock){
        STOCK = stock;
    }
    public NEC3ServerShop(){
        STOCK = new ArrayList<>();
        STOCK.add(new ShopItem(NEC3Config.ITEM_1.get(),NEC3Config.ITEM_1_AMOUNT.get(),NEC3Config.ITEM_1_LOWER.get(),NEC3Config.ITEM_1_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_2.get(),NEC3Config.ITEM_2_AMOUNT.get(),NEC3Config.ITEM_2_LOWER.get(),NEC3Config.ITEM_2_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_3.get(),NEC3Config.ITEM_3_AMOUNT.get(),NEC3Config.ITEM_3_LOWER.get(),NEC3Config.ITEM_3_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_4.get(),NEC3Config.ITEM_4_AMOUNT.get(),NEC3Config.ITEM_4_LOWER.get(),NEC3Config.ITEM_4_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_5.get(),NEC3Config.ITEM_5_AMOUNT.get(),NEC3Config.ITEM_5_LOWER.get(),NEC3Config.ITEM_5_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_6.get(),NEC3Config.ITEM_6_AMOUNT.get(),NEC3Config.ITEM_6_LOWER.get(),NEC3Config.ITEM_6_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_7.get(),NEC3Config.ITEM_7_AMOUNT.get(),NEC3Config.ITEM_7_LOWER.get(),NEC3Config.ITEM_7_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_8.get(),NEC3Config.ITEM_8_AMOUNT.get(),NEC3Config.ITEM_8_LOWER.get(),NEC3Config.ITEM_8_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_9.get(),NEC3Config.ITEM_9_AMOUNT.get(),NEC3Config.ITEM_9_LOWER.get(),NEC3Config.ITEM_9_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_10.get(),NEC3Config.ITEM_10_AMOUNT.get(),NEC3Config.ITEM_10_LOWER.get(),NEC3Config.ITEM_10_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_11.get(),NEC3Config.ITEM_11_AMOUNT.get(),NEC3Config.ITEM_11_LOWER.get(),NEC3Config.ITEM_11_UPPER.get()));
        STOCK.add(new ShopItem(NEC3Config.ITEM_12.get(),NEC3Config.ITEM_12_AMOUNT.get(),NEC3Config.ITEM_12_LOWER.get(),NEC3Config.ITEM_12_UPPER.get()));

    }

}
