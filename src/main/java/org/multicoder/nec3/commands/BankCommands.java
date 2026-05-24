package org.multicoder.nec3.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.command.EnumArgument;
import org.multicoder.nec3.init.NEC3DataAttachments;
import org.multicoder.nec3.init.NEC3Items;
import org.multicoder.nec3.util.Denomination;
import org.multicoder.nec3.util.Formatting;

public class BankCommands {
    public static void RegisterCommands(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(Commands.literal(Component.translatable("command.nec3.bank").getString()).then(Commands.literal(Component.translatable("command.nec3.balance").getString()).executes(BankCommands::Balance))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("command.nec3.bank").getString()).then(Commands.literal(Component.translatable("command.nec3.deposit").getString()).executes(BankCommands::DepositHeld))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("command.nec3.bank").getString()).then(Commands.literal(Component.translatable("command.nec3.deposit").getString()).then(Commands.argument("Slot", IntegerArgumentType.integer(1,9)).executes(BankCommands::DepositSlot)))).createBuilder().build();
        dispatcher.register(Commands.literal(Component.translatable("command.nec3.bank").getString()).then(Commands.literal(Component.translatable("command.nec3.withdraw").getString()).then(Commands.argument("Denomination", EnumArgument.enumArgument(Denomination.class)).then(Commands.argument("Amount",IntegerArgumentType.integer(1,64)).executes(BankCommands::Withdraw))))).createBuilder().build();
    }

    private static int Withdraw(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        Denomination selected = context.getArgument("Denomination", Denomination.class);
        int Amount = IntegerArgumentType.getInteger(context,"Amount");
        float Balance = player.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        float Requested = 0F;
        Item RequestedItem = null;
        switch (selected){
            case PENNY -> {
                Requested = (0.01F * Amount);
                RequestedItem = NEC3Items.COIN_1.asItem();
            }
            case NICKEL -> {
                Requested = (0.05F * Amount);
                RequestedItem = NEC3Items.COIN_5.asItem();
            }
            case DIME -> {
                Requested = (0.1F * Amount);
                RequestedItem = NEC3Items.COIN_10.asItem();
            }
            case QUARTER -> {
                Requested = (0.25F * Amount);
                RequestedItem = NEC3Items.COIN_25.asItem();
            }
            case ONE -> {
                Requested = (1F * Amount);
                RequestedItem = NEC3Items.NOTE_1.asItem();
            }
            case FIVE -> {
                Requested = (5F * Amount);
                RequestedItem = NEC3Items.NOTE_5.asItem();
            }
            case TEN -> {
                Requested = (10F * Amount);
                RequestedItem = NEC3Items.NOTE_10.asItem();
            }
            case TWENTY -> {
                Requested = (20F * Amount);
                RequestedItem = NEC3Items.NOTE_20.asItem();
            }
            case FIFTY -> {
                Requested = (50F * Amount);
                RequestedItem = NEC3Items.NOTE_50.asItem();
            }
            case ONE_HUNDRED -> {
                Requested = (100F * Amount);
                RequestedItem = NEC3Items.NOTE_100.asItem();
            }
            case FIVE_HUNDRED -> {
                Requested = (500F * Amount);
                RequestedItem = NEC3Items.NOTE_500.asItem();
            }
        }
        if(Balance >= Requested){
            ItemStack stack = new ItemStack(RequestedItem,Amount);
            Balance -= Requested;
            Balance = Formatting.Apply(Balance);
            player.setData(NEC3DataAttachments.PLAYER_ACCOUNT,Balance);
            player.addItem(stack);
            player.sendSystemMessage(Component.translatable("text.nec3.withdraw",Formatting.Apply(Requested)));
        }
        else{
            player.sendSystemMessage(Component.translatable("text.nec3.withdraw_fail",Formatting.Apply(Requested)));
        }
        return 0;
    }

    private static int DepositSlot(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        ItemStack selected = player.getInventory().items.get(IntegerArgumentType.getInteger(context,"Slot") - 1);
        Item item = selected.getItem();
        int Amount = selected.getCount();
        float Addition = 0F;
        if(item == NEC3Items.COIN_1.asItem()){
            Addition = (0.01F * Amount);
        }else if(item == NEC3Items.COIN_5.asItem()){
            Addition = (0.05F * Amount);
        }else if(item == NEC3Items.COIN_10.asItem()){
            Addition = (0.1F * Amount);
        }else if(item == NEC3Items.COIN_25.asItem()){
            Addition = (0.25F * Amount);
        }else if(item == NEC3Items.NOTE_1.asItem()){
            Addition = (1F * Amount);
        }else if(item == NEC3Items.NOTE_5.asItem()){
            Addition = (5F * Amount);
        }else if(item == NEC3Items.NOTE_10.asItem()){
            Addition = (10F * Amount);
        }else if(item == NEC3Items.NOTE_20.asItem()){
            Addition = (20F * Amount);
        }else if(item == NEC3Items.NOTE_50.asItem()){
            Addition = (50F * Amount);
        }else if(item == NEC3Items.NOTE_100.asItem()){
            Addition = (100F * Amount);
        }else if(item == NEC3Items.NOTE_500.asItem()){
            Addition = (500F * Amount);
        }
        float Balance = player.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        Balance += Addition;
        Balance = Formatting.Apply(Balance);
        player.sendSystemMessage(Component.translatable("text.nec3.deposit",Formatting.Apply(Addition)));
        player.setData(NEC3DataAttachments.PLAYER_ACCOUNT,Balance);
        player.getInventory().items.set(IntegerArgumentType.getInteger(context,"Slot") - 1,ItemStack.EMPTY);
        return 0;
    }

    private static int DepositHeld(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        ItemStack held = player.getMainHandItem();
        Item item = held.getItem();
        int Amount = held.getCount();
        float Addition = 0F;
        if(item == NEC3Items.COIN_1.asItem()){
            Addition = (0.01F * Amount);
        }else if(item == NEC3Items.COIN_5.asItem()){
            Addition = (0.05F * Amount);
        }else if(item == NEC3Items.COIN_10.asItem()){
            Addition = (0.1F * Amount);
        }else if(item == NEC3Items.COIN_25.asItem()){
            Addition = (0.25F * Amount);
        }else if(item == NEC3Items.NOTE_1.asItem()){
            Addition = (1F * Amount);
        }else if(item == NEC3Items.NOTE_5.asItem()){
            Addition = (5F * Amount);
        }else if(item == NEC3Items.NOTE_10.asItem()){
            Addition = (10F * Amount);
        }else if(item == NEC3Items.NOTE_20.asItem()){
            Addition = (20F * Amount);
        }else if(item == NEC3Items.NOTE_50.asItem()){
            Addition = (50F * Amount);
        }else if(item == NEC3Items.NOTE_100.asItem()){
            Addition = (100F * Amount);
        }else if(item == NEC3Items.NOTE_500.asItem()){
            Addition = (500F * Amount);
        }
        float Balance = player.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        Balance += Addition;
        Balance = Formatting.Apply(Balance);
        player.sendSystemMessage(Component.translatable("text.nec3.deposit",Formatting.Apply(Addition)));
        player.setData(NEC3DataAttachments.PLAYER_ACCOUNT,Balance);
        player.setItemInHand(InteractionHand.MAIN_HAND,ItemStack.EMPTY);
        return 0;
    }

    private static int Balance(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        float Balance = player.getData(NEC3DataAttachments.PLAYER_ACCOUNT);
        Balance = Formatting.Apply(Balance);
        player.sendSystemMessage(Component.translatable("text.nec3.balance",Balance));
        return 0;
    }
}
