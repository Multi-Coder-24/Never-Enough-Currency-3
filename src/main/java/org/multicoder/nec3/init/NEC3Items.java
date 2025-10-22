package org.multicoder.nec3.init;

import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.multicoder.nec3.NEC3;

import java.util.function.Function;

public class NEC3Items {
    public static void Initialize() {}

    public static final Item COIN_1 = register("coin_1",Item::new,new Item.Settings());
    public static final Item COIN_5 = register("coin_5",Item::new,new Item.Settings());
    public static final Item COIN_10 = register("coin_10",Item::new,new Item.Settings());
    public static final Item COIN_25 = register("coin_25",Item::new,new Item.Settings());
    public static final Item NOTE_1 = register("note_1",Item::new,new Item.Settings());
    public static final Item NOTE_5 = register("note_5",Item::new,new Item.Settings());
    public static final Item NOTE_10 = register("note_10",Item::new,new Item.Settings());
    public static final Item NOTE_20 = register("note_20",Item::new,new Item.Settings());
    public static final Item NOTE_50 = register("note_50",Item::new,new Item.Settings());
    public static final Item NOTE_100 = register("note_100",Item::new,new Item.Settings());
    public static final Item NOTE_500 = register("note_500",Item::new,new Item.Settings());

    public static Item register(String name, Function<Item.Settings, Item> item,Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM,Identifier.of(NEC3.MOD_ID,name));
        Item retVal = item.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM,itemKey,retVal);
        return retVal;
    }
}
