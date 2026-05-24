package org.multicoder.nec3.event;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.multicoder.nec3.NEC3;
import org.multicoder.nec3.network.ShopOpenS2CPacket;
import org.multicoder.nec3.screen.ShopScreen;

@EventBusSubscriber(modid = NEC3.MODID,value = Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    private static void RegisterPayloads(RegisterClientPayloadHandlersEvent event){
        event.register(ShopOpenS2CPacket.TYPE,((payload, context) -> {
            Minecraft.getInstance().setScreen(new ShopScreen(payload.shop()));
        }));
    }
}
