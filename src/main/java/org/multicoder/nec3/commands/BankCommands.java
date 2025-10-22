package org.multicoder.nec3.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import org.multicoder.nec3.data.NEC3Account;
import org.multicoder.nec3.data.NEC3AttachmentTypes;
import org.multicoder.nec3.util.CurrencyFormattings;
import org.multicoder.nec3.util.Denomination;

import java.util.Objects;

@SuppressWarnings("all")
public class BankCommands {
    public static int Balance(CommandContext<ServerCommandSource> context) {
        NEC3Account account = Objects.requireNonNull(context.getSource().getPlayer()).getAttachedOrCreate(NEC3AttachmentTypes.ACCOUNT_TYPE);
        context.getSource().getPlayer().sendMessage(Text.translatable("text.nec3.balance", CurrencyFormattings.ApplyFormatting(account.Balance())),false);
        return 0;
    }

    public static int Deposit(CommandContext<ServerCommandSource> context) {
        ItemStack stack = Objects.requireNonNull(context.getSource().getPlayer()).getMainHandStack();
        Denomination denomination = Denomination.getDenomination(stack);
        if(denomination != null){
            int Amount = stack.getCount();
            float toAdd = denomination.getTotal(Amount);
            NEC3Account account = context.getSource().getPlayer().getAttached(NEC3AttachmentTypes.ACCOUNT_TYPE);
            account = account.Deposit(toAdd);
            context.getSource().getPlayer().setAttached(NEC3AttachmentTypes.ACCOUNT_TYPE, account);
            context.getSource().getPlayer().setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
            context.getSource().getPlayer().sendMessage(Text.translatable("text.nec3.deposit",CurrencyFormattings.ApplyFormatting(toAdd)),false);
            return 0;
        }
        return 1;
    }

    public static int Withdraw(CommandContext<ServerCommandSource> context) {
        Denomination value = context.getArgument("denomination", Denomination.class);
        int amount = IntegerArgumentType.getInteger(context, "amount");
        NEC3Account account = context.getSource().getPlayer().getAttached(NEC3AttachmentTypes.ACCOUNT_TYPE);
        Object[] RetData = account.Withdraw(value.getTotal(amount));
        if((boolean)  RetData[1]) {
            context.getSource().getPlayer().setAttached(NEC3AttachmentTypes.ACCOUNT_TYPE, (NEC3Account)RetData[0]);
            ItemStack money = value.getWithdraw(amount);
            context.getSource().getPlayer().getInventory().offerOrDrop(money);
            context.getSource().getPlayer().sendMessage(Text.translatable("text.nec3.withdraw",CurrencyFormattings.ApplyFormatting(value.getTotal(amount))),false);
            return 0;
        }
        context.getSource().getPlayer().sendMessage(Text.translatable("text.nec3.withdraw_fail",CurrencyFormattings.ApplyFormatting(value.getTotal(amount))),false);
        return 1;
    }
}
