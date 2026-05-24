package org.multicoder.nec3.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.multicoder.nec3.NEC3;
import org.multicoder.nec3.init.NEC3Items;
import org.multicoder.nec3.init.NEC3Tabs;
import org.multicoder.nec3.network.ShopOpenS2CPacket;
import org.multicoder.nec3.network.ShopPurchaseC2SPacket;

@EventBusSubscriber(modid = NEC3.MODID)
public class ModEvents {

    @SubscribeEvent
    private static void RegisterPayloads(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(ShopOpenS2CPacket.TYPE,ShopOpenS2CPacket.STREAM_CODEC);
        registrar.playToServer(ShopPurchaseC2SPacket.TYPE,ShopPurchaseC2SPacket.STREAM_CODEC,ShopPurchaseC2SPacket::HandlePacket);
    }
    @SubscribeEvent
    private static void AppendCreativeTab(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == NEC3Tabs.MONEY.getKey()){
            event.accept(NEC3Items.COIN_1.asItem());
            event.accept(NEC3Items.COIN_5.asItem());
            event.accept(NEC3Items.COIN_10.asItem());
            event.accept(NEC3Items.COIN_25.asItem());
            event.accept(NEC3Items.NOTE_1.asItem());
            event.accept(NEC3Items.NOTE_5.asItem());
            event.accept(NEC3Items.NOTE_10.asItem());
            event.accept(NEC3Items.NOTE_20.asItem());
            event.accept(NEC3Items.NOTE_50.asItem());
            event.accept(NEC3Items.NOTE_100.asItem());
            event.accept(NEC3Items.NOTE_500.asItem());
        }
    }

}
