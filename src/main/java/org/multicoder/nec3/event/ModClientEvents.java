package org.multicoder.nec3.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.multicoder.nec3.NEC3;
import org.multicoder.nec3.network.ShopOpenS2CPacket;

@EventBusSubscriber(modid = NEC3.MODID,bus = EventBusSubscriber.Bus.MOD,value = Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    private static void RegisterPayloads(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(ShopOpenS2CPacket.TYPE,ShopOpenS2CPacket.STREAM_CODEC,ShopOpenS2CPacket::HandlePayload);
    }
}
