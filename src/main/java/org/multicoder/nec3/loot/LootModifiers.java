package org.multicoder.nec3.loot;

import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.Identifier;
import org.multicoder.nec3.init.NEC3Items;

import java.util.List;

public class LootModifiers
{
    public static void ModifyEntity(LootContext context, List<ItemStack> drops, Identifier id) {
        String entity = id.getPath().split("/")[1];
        int Amount = context.getRandom().nextBetween(1,4);
        switch (entity) {
            case "creeper", "spider", "skeleton", "zombie" -> drops.add(new ItemStack(NEC3Items.COIN_10, Amount));
            case "magma_cube" -> drops.add(new ItemStack(NEC3Items.COIN_1, Amount));
            case "enderman", "cave_spider", "drowned", "piglin", "pillager", "shulker", "husk" ->
                    drops.add(new ItemStack(NEC3Items.COIN_25, Amount));
            case "evoker", "ghast", "hoglin", "vex", "witch" -> drops.add(new ItemStack(NEC3Items.NOTE_1, Amount));
            case "phantom", "wither_skeleton" -> drops.add(new ItemStack(NEC3Items.NOTE_5, Amount));
            case "piglin_brute", "ravager" -> drops.add(new ItemStack(NEC3Items.NOTE_10, Amount));
            case "ender_dragon" -> drops.add(new ItemStack(NEC3Items.NOTE_100, Amount));
            case "wither", "warden" -> drops.add(new ItemStack(NEC3Items.NOTE_500, Amount));
        }
    }
}
