package org.multicoder.nec3.init;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.nec3.NEC3;

public class NEC3Items {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NEC3.MODID);

    public static final DeferredItem<?> COIN_1 = ITEMS.register("coin_1",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> COIN_5 = ITEMS.register("coin_5",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> COIN_10 = ITEMS.register("coin_10",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> COIN_25 = ITEMS.register("coin_25",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_1 = ITEMS.register("note_1",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_5 = ITEMS.register("note_5",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_10 = ITEMS.register("note_10",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_20 = ITEMS.register("note_20",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_50 = ITEMS.register("note_50",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_100 = ITEMS.register("note_100",() -> new Item(new Item.Properties()));
    public static final DeferredItem<?> NOTE_500 = ITEMS.register("note_500",() -> new Item(new Item.Properties()));
}
