package org.multicoder.nec3.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import org.multicoder.nec3.init.NEC3DataAttachments;
import org.multicoder.nec3.network.ShopOpenS2CPacket;
import org.multicoder.nec3.shop.ShopTimer;
import org.multicoder.nec3.util.Formatting;

import java.awt.*;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public class EconomyCommands {
    public static void RegisterCommands(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(literal(Component.translatable("command.nec3.shop").getString()).then(literal(Component.translatable("command.nec3.open").getString()).executes(EconomyCommands::OpenShopScreen))).createBuilder().build();
        dispatcher.register(literal(Component.translatable("command.nec3.bank").getString()).then(literal(Component.translatable("command.nec3.pay").getString()).then(argument("Player", EntityArgument.player()).then(argument("Amount", FloatArgumentType.floatArg(0.01F)).executes(EconomyCommands::PayPlayer))))).createBuilder().build();
    }

    private static int PayPlayer(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer payor = context.getSource().getPlayerOrException();
        ServerPlayer payee = EntityArgument.getPlayer(context,"Player");
        float Amount = FloatArgumentType.getFloat(context,"Amount");
        float payorBalance = payor.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        float payeeBalance = payee.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        if(payorBalance >= Amount){
            payorBalance -= Amount;
            payeeBalance += Amount;
            payorBalance = Formatting.Apply(payorBalance);
            payeeBalance = Formatting.Apply(payeeBalance);
            payor.sendSystemMessage(Component.translatable("text.nec3.pay_out",Formatting.Apply(Amount),payee.getDisplayName()));
            payee.sendSystemMessage(Component.translatable("text.nec3.pay_in",Formatting.Apply(Amount),payor.getDisplayName()));
            payor.setData(NEC3DataAttachments.PLAYER_ACCOUNT,Formatting.Apply(payorBalance));
            payee.setData(NEC3DataAttachments.PLAYER_ACCOUNT,Formatting.Apply(payeeBalance));
        }
        else{
            payor.sendSystemMessage(Component.translatable("text.nec3.pay_out_fail",payee.getDisplayName(),Formatting.Apply(Amount)));
            payee.sendSystemMessage(Component.translatable("text.nec3.pay_in_fail",payor.getDisplayName(),Formatting.Apply(Amount)));
        }
        return 0;
    }

    private static int OpenShopScreen(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        PacketDistributor.sendToPlayer(context.getSource().getPlayerOrException(),new ShopOpenS2CPacket(ShopTimer.INSTANCE));
        return 0;
    }
}
