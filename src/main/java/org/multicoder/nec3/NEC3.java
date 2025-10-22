package org.multicoder.nec3;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.command.argument.serialize.ConstantArgumentSerializer;
import net.minecraft.util.Identifier;
import org.multicoder.nec3.commands.CommandsRegister;
import org.multicoder.nec3.commands.arguments.DenominationArgumentType;
import org.multicoder.nec3.data.NEC3AttachmentTypes;
import org.multicoder.nec3.loot.LootModifiers;
import net.fabricmc.fabric.api.command.v2.*;
import org.multicoder.nec3.init.*;

@SuppressWarnings("all")
public class NEC3 implements ModInitializer {
    public static final String MOD_ID = "nec3";
    @Override
    public void onInitialize() {
        NEC3Items.Initialize();
        NEC3Tabs.Initialize();
        ArgumentTypeRegistry.registerArgumentType(Identifier.of(MOD_ID,"denomination"), DenominationArgumentType.class, ConstantArgumentSerializer.of(DenominationArgumentType::denomination));
        ServerPlayerEvents.JOIN.register(join -> join.getAttachedOrCreate(NEC3AttachmentTypes.ACCOUNT_TYPE));
        CommandRegistrationCallback.EVENT.register(CommandsRegister::register);
        LootTableEvents.MODIFY_DROPS.register((entry, context, drops) -> {Identifier id = entry.getKey().get().getValue();if(id.getPath().startsWith("entities/")) {LootModifiers.ModifyEntity(context,drops,id);}});
    }
}
