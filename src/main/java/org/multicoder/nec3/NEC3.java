package org.multicoder.nec3;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.ArgumentTypeRegistry;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.command.argument.serialize.ConstantArgumentSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.multicoder.nec3.commands.CommandsRegister;
import org.multicoder.nec3.commands.arguments.DenominationArgumentType;
import org.multicoder.nec3.data.NEC3AttachmentTypes;
import org.multicoder.nec3.init.NEC3Items;
import org.multicoder.nec3.init.NEC3Tabs;

public class NEC3 implements ModInitializer {
    public static final String MOD_ID = "nec3";
    @Override
    public void onInitialize() {
        NEC3Items.Initialize();
        NEC3Tabs.Initialize();
        ArgumentTypeRegistry.registerArgumentType(Identifier.of(MOD_ID,"denomination"), DenominationArgumentType.class, ConstantArgumentSerializer.of(DenominationArgumentType::denomination));
        ServerPlayerEvents.JOIN.register(join ->{
            join.getAttachedOrCreate(NEC3AttachmentTypes.ACCOUNT_TYPE);
        });
        CommandRegistrationCallback.EVENT.register(CommandsRegister::register);
    }
}
