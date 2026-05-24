package org.multicoder.nec3.init;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.multicoder.nec3.NEC3;

public class NEC3Items {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NEC3.MODID);

    public static final DeferredItem<?> COIN_1 = ITEMS.registerSimpleItem("coin_1",new Item.Properties());
    public static final DeferredItem<?> COIN_5 = ITEMS.registerSimpleItem("coin_5",new Item.Properties());
    public static final DeferredItem<?> COIN_10 = ITEMS.registerSimpleItem("coin_10",new Item.Properties());
    public static final DeferredItem<?> COIN_25 = ITEMS.registerSimpleItem("coin_25",new Item.Properties());
    public static final DeferredItem<?> NOTE_1 = ITEMS.registerSimpleItem("note_1",new Item.Properties());
    public static final DeferredItem<?> NOTE_5 = ITEMS.registerSimpleItem("note_5",new Item.Properties());
    public static final DeferredItem<?> NOTE_10 = ITEMS.registerSimpleItem("note_10",new Item.Properties());
    public static final DeferredItem<?> NOTE_20 = ITEMS.registerSimpleItem("note_20",new Item.Properties());
    public static final DeferredItem<?> NOTE_50 = ITEMS.registerSimpleItem("note_50",new Item.Properties());
    public static final DeferredItem<?> NOTE_100 = ITEMS.registerSimpleItem("note_100",new Item.Properties());
    public static final DeferredItem<?> NOTE_500 = ITEMS.registerSimpleItem("note_500",new Item.Properties());
}
