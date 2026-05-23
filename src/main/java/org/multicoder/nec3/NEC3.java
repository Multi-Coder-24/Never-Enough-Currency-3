package org.multicoder.nec3;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.multicoder.nec3.config.NEC3Config;
import org.multicoder.nec3.init.NEC3DataAttachments;
import org.multicoder.nec3.init.NEC3Items;
import org.multicoder.nec3.init.NEC3Tabs;
import org.multicoder.nec3.loot.NEC3LootModifiers;
import org.multicoder.nec3.util.Formatting;
import org.slf4j.Logger;

@Mod(NEC3.MODID)
@SuppressWarnings("unused")
public class NEC3 {
    public static final String MODID = "nec3";
    public static final Logger LOGGER = LogUtils.getLogger();
    public NEC3(IEventBus modEventBus, ModContainer modContainer) {
        NEC3Items.ITEMS.register(modEventBus);
        NEC3Tabs.TABS.register(modEventBus);
        NEC3DataAttachments.ATTACHMENTS.register(modEventBus);
        NEC3LootModifiers.MODIFIERS.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.SERVER, NEC3Config.SPEC);
        Formatting.Setup();
    }
}
