package org.multicoder.nec3.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import org.multicoder.nec3.commands.arguments.DenominationArgumentType;

@SuppressWarnings("unused")
public class CommandsRegister {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment) {
        dispatcher.register(CommandManager.literal("bank").then(CommandManager.literal("withdraw").then(CommandManager.argument("denomination",new DenominationArgumentType()).then(CommandManager.argument("amount", IntegerArgumentType.integer(1)).executes(BankCommands::Withdraw))))).createBuilder().build();
        dispatcher.register(CommandManager.literal("bank").then(CommandManager.literal("deposit").executes(BankCommands::Deposit))).createBuilder().build();
        dispatcher.register(CommandManager.literal("bank").then(CommandManager.literal("balance").executes(BankCommands::Balance))).createBuilder().build();
        dispatcher.register(CommandManager.literal("pay").then(CommandManager.argument("player", EntityArgumentType.player()).then(CommandManager.argument("amount", FloatArgumentType.floatArg(0.00F)).executes(EconomyCommands::PayPlayer)))).createBuilder().build();
    }


}
