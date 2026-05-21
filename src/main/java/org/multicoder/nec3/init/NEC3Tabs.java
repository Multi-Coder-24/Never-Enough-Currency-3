package org.multicoder.nec3.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.nec3.NEC3;

public class NEC3Tabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NEC3.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> MONEY = TABS.register("money",() -> CreativeModeTab.builder().icon(() -> new ItemStack(NEC3Items.NOTE_1.asItem())).title(Component.translatable("itemGroup.nec3.money")).build());
}
