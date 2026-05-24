package org.multicoder.nec3.screen;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.network.registration.ClientNetworkRegistry;
import net.neoforged.neoforge.network.PacketDistributor;
import org.multicoder.nec3.network.ShopPurchaseC2SPacket;
import org.multicoder.nec3.shop.NEC3ServerShop;
import org.multicoder.nec3.util.Formatting;

public class ShopScreen extends Screen {
    public static Button ITEM_1;
    public static Button ITEM_2;
    public static Button ITEM_3;
    public static Button ITEM_4;
    public static Button ITEM_5;
    public static Button ITEM_6;
    public static Button ITEM_7;
    public static Button ITEM_8;
    public static Button ITEM_9;
    public static Button ITEM_10;
    public static Button ITEM_11;
    public static Button ITEM_12;
    public ShopScreen(NEC3ServerShop shop) {
        super(Component.translatable("screen.nec3.shop"));
        ITEM_1 = Button.builder(shop.STOCK.get(0).Product.getDisplayName(),this::Press).build();
        ITEM_2 = Button.builder(shop.STOCK.get(1).Product.getDisplayName(),this::Press).build();
        ITEM_3 = Button.builder(shop.STOCK.get(2).Product.getDisplayName(),this::Press).build();
        ITEM_4 = Button.builder(shop.STOCK.get(3).Product.getDisplayName(),this::Press).build();
        ITEM_5 = Button.builder(shop.STOCK.get(4).Product.getDisplayName(),this::Press).build();
        ITEM_6 = Button.builder(shop.STOCK.get(5).Product.getDisplayName(), this::Press).build();
        ITEM_7 = Button.builder(shop.STOCK.get(6).Product.getDisplayName(),this::Press).build();
        ITEM_8 = Button.builder(shop.STOCK.get(7).Product.getDisplayName(),this::Press).build();
        ITEM_9 = Button.builder(shop.STOCK.get(8).Product.getDisplayName(),this::Press).build();
        ITEM_10 = Button.builder(shop.STOCK.get(9).Product.getDisplayName(),this::Press).build();
        ITEM_11 = Button.builder(shop.STOCK.get(10).Product.getDisplayName(),this::Press).build();
        ITEM_12 = Button.builder(shop.STOCK.get(11).Product.getDisplayName(),this::Press).build();
        ITEM_1.setPosition(50,50);
        ITEM_2.setPosition(50,70);
        ITEM_3.setPosition(50,90);
        ITEM_4.setPosition(50,110);
        ITEM_5.setPosition(50,130);
        ITEM_6.setPosition(50,150);
        ITEM_7.setPosition(250,50);
        ITEM_8.setPosition(250,70);
        ITEM_9.setPosition(250,90);
        ITEM_10.setPosition(250,110);
        ITEM_11.setPosition(250,130);
        ITEM_12.setPosition(250,150);
        ITEM_1.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(0).Price))));
        ITEM_2.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(1).Price))));
        ITEM_3.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(2).Price))));
        ITEM_4.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(3).Price))));
        ITEM_5.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(4).Price))));
        ITEM_6.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(5).Price))));
        ITEM_7.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(6).Price))));
        ITEM_8.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(7).Price))));
        ITEM_9.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(8).Price))));
        ITEM_10.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(9).Price))));
        ITEM_11.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(10).Price))));
        ITEM_12.setTooltip(Tooltip.create(Component.translatable("text.nec3.shop_price",Formatting.ApplyProduct(shop.STOCK.get(11).Price))));
        addRenderableWidget(ITEM_1);
        addRenderableWidget(ITEM_2);
        addRenderableWidget(ITEM_3);
        addRenderableWidget(ITEM_4);
        addRenderableWidget(ITEM_5);
        addRenderableWidget(ITEM_6);
        addRenderableWidget(ITEM_7);
        addRenderableWidget(ITEM_8);
        addRenderableWidget(ITEM_9);
        addRenderableWidget(ITEM_10);
        addRenderableWidget(ITEM_11);
        addRenderableWidget(ITEM_12);
    }

    private void Press(Button button) {
        if(button == ITEM_1){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(0));
        }
        else if(button == ITEM_2){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(1));
        }
        else if(button == ITEM_3){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(2));
        }
        else if(button == ITEM_4){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(3));
        }
        else if(button == ITEM_5){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(4));
        }
        else if(button == ITEM_6){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(5));
        }
        else if(button == ITEM_7){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(6));
        }
        else if(button == ITEM_8){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(7));
        }
        else if(button == ITEM_9){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(8));
        }
        else if(button == ITEM_10){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(9));
        }
        else if(button == ITEM_11){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(10));
        }
        else if(button == ITEM_12){
            ClientPacketDistributor.sendToServer(new ShopPurchaseC2SPacket(11));
        }
    }
}
