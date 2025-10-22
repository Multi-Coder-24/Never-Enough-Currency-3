package org.multicoder.nec3.init;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.multicoder.nec3.NEC3;

public class NEC3Tabs {
    public static void Initialize() {}

    public static final ItemGroup NEC3_MONEY = Registry.register(Registries.ITEM_GROUP, Identifier.of(NEC3.MOD_ID,"money"), FabricItemGroup.builder().displayName(Text.translatable("itemGroup.nec3.money")).icon(() -> new ItemStack(NEC3Items.COIN_1)).entries((displayContext, entries) -> {entries.add(new ItemStack(NEC3Items.COIN_1));entries.add(new ItemStack(NEC3Items.COIN_5));entries.add(new ItemStack(NEC3Items.COIN_10));entries.add(new ItemStack(NEC3Items.COIN_25));entries.add(new ItemStack(NEC3Items.NOTE_1));entries.add(new ItemStack(NEC3Items.NOTE_5));entries.add(new ItemStack(NEC3Items.NOTE_10));entries.add(new ItemStack(NEC3Items.NOTE_20));entries.add(new ItemStack(NEC3Items.NOTE_50));entries.add(new ItemStack(NEC3Items.NOTE_100));entries.add(new ItemStack(NEC3Items.NOTE_500));}).build());
}
