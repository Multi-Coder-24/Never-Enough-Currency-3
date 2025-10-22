package org.multicoder.nec3.commands;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.multicoder.nec3.data.NEC3Account;
import org.multicoder.nec3.data.NEC3AttachmentTypes;
import org.multicoder.nec3.util.CurrencyFormattings;

@SuppressWarnings("all")
public class EconomyCommands {
    public static int PayPlayer(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity payor = context.getSource().getPlayer();
        ServerPlayerEntity payee = EntityArgumentType.getPlayer(context, "player");
        float amount = FloatArgumentType.getFloat(context, "amount");
        NEC3Account payorAccount = payor.getAttached(NEC3AttachmentTypes.ACCOUNT_TYPE);
        NEC3Account payeeAccount = payee.getAttached(NEC3AttachmentTypes.ACCOUNT_TYPE);
        Object[] ReturnValue = payorAccount.Payor(amount);
        if((boolean) ReturnValue[1]){
            payeeAccount = payeeAccount.Payee(amount);
            payorAccount = (NEC3Account) ReturnValue[0];
            payor.setAttached(NEC3AttachmentTypes.ACCOUNT_TYPE, payorAccount);
            payee.setAttached(NEC3AttachmentTypes.ACCOUNT_TYPE, payeeAccount);
            payor.sendMessage(Text.translatable("text.nec3.pay_out", CurrencyFormattings.ApplyFormatting(amount),payee.getName().getString()));
            payee.sendMessage(Text.translatable("text.nec3.pay_in", CurrencyFormattings.ApplyFormatting(amount),payor.getName().getString()));
        }
        else{
            payor.sendMessage(Text.translatable("text.nec3.pay_out_fail",payee.getName().getString(), CurrencyFormattings.ApplyFormatting(amount)));
            payee.sendMessage(Text.translatable("text.nec3.pay_in_fail",payor.getName().getString(), CurrencyFormattings.ApplyFormatting(amount)));
        }
        return 0;
    }
}
