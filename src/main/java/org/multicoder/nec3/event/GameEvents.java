package org.multicoder.nec3.event;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.multicoder.nec3.NEC3;
import org.multicoder.nec3.commands.BankCommands;
import org.multicoder.nec3.commands.EconomyCommands;
import org.multicoder.nec3.init.NEC3DataAttachments;
import org.multicoder.nec3.init.NEC3Items;
import org.multicoder.nec3.init.NEC3Tabs;
import org.multicoder.nec3.network.ShopOpenS2CPacket;
import org.multicoder.nec3.network.ShopPurchaseC2SPacket;
import org.multicoder.nec3.shop.NEC3ServerShop;
import org.multicoder.nec3.shop.ShopTimer;

@EventBusSubscriber(modid = NEC3.MODID)
public class GameEvents {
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

    @SubscribeEvent
    private static void OnPlayerJoin(PlayerEvent.PlayerLoggedInEvent event){
        Player player = event.getEntity();
        if(!player.hasData(NEC3DataAttachments.PLAYER_ACCOUNT.get())){
            player.setData(NEC3DataAttachments.PLAYER_ACCOUNT.get(),0.0F);
        }
    }

    @SubscribeEvent
    private static void ServerStarted(ServerStartedEvent event){
        ShopTimer.INSTANCE = new NEC3ServerShop();
        ShopTimer.Scheduler();
    }
    @SubscribeEvent
    private static void ServerStopping(ServerStoppingEvent event){
        ShopTimer.CancelSchedule();
    }

    @SubscribeEvent
    private static void RegisterPayloads(RegisterPayloadHandlersEvent event){
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToClient(ShopOpenS2CPacket.TYPE,ShopOpenS2CPacket.STREAM_CODEC,ShopOpenS2CPacket::HandlePayload);
        registrar.playToServer(ShopPurchaseC2SPacket.TYPE,ShopPurchaseC2SPacket.STREAM_CODEC,ShopPurchaseC2SPacket::HandlePacket);
    }

    @SubscribeEvent
    private static void RegisterCommands(RegisterCommandsEvent event){
       CommandDispatcher<CommandSourceStack> Dispatcher =  event.getDispatcher();
        BankCommands.RegisterCommands(Dispatcher);
        EconomyCommands.RegisterCommands(Dispatcher);
    }
}
