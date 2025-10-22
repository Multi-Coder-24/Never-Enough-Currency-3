package org.multicoder.nec3.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import org.multicoder.nec3.commands.arguments.DenominationArgumentType;
import org.multicoder.nec3.data.NEC3Account;
import org.multicoder.nec3.data.NEC3AttachmentTypes;
import org.multicoder.nec3.util.CurrencyFormattings;
import org.multicoder.nec3.util.Denomination;

import java.util.Objects;

public class CommandsRegister {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment) {
        dispatcher.register(CommandManager.literal("bank").then(CommandManager.literal("withdraw").then(CommandManager.argument("denomination",new DenominationArgumentType()).then(CommandManager.argument("amount", IntegerArgumentType.integer(1)).executes(BankCommands::Withdraw))))).createBuilder().build();
        dispatcher.register(CommandManager.literal("bank").then(CommandManager.literal("deposit").executes(BankCommands::Deposit))).createBuilder().build();
        dispatcher.register(CommandManager.literal("bank").then(CommandManager.literal("balance").executes(BankCommands::Balance))).createBuilder().build();
    }


}
