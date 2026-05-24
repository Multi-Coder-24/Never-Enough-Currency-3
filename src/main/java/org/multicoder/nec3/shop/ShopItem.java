package org.multicoder.nec3.shop;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Random;
@SuppressWarnings("all")
public class ShopItem {
    public ItemStack Product;
    public float Price;
    public final float MaxPrice;
    public final float MinPrice;
    public static final Codec<ShopItem> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ItemStack.OPTIONAL_CODEC.fieldOf("product").forGetter(ShopItem::Product),
            Codec.FLOAT.fieldOf("price").forGetter(ShopItem::Price),
            Codec.FLOAT.fieldOf("max_price").forGetter(ShopItem::MaxPrice),
            Codec.FLOAT.fieldOf("min_price").forGetter(ShopItem::MinPrice)).apply(instance, ShopItem::new));

    public ShopItem(String Name,int Amount,float Minprice,float Maxprice){
        MaxPrice = Maxprice;
        MinPrice = Minprice;
        Item Sale = BuiltInRegistries.ITEM.get(ResourceLocation.parse(Name)).get().value();
        Product = new ItemStack(Sale,Amount);
        CyclePrice(new Random());
    }
    ShopItem(ItemStack stack,float price,float min,float max){
        Product = stack;
        Price = price;
        MinPrice = min;
        MaxPrice = max;
    }

    public ItemStack Product(){
        return Product;
    }
    public float Price(){
        return Price;
    }
    public float MaxPrice(){
        return MaxPrice;
    }
    public float MinPrice(){
        return MinPrice;
    }
    public void CyclePrice(Random rand){
        Price = rand.nextFloat(MinPrice,MaxPrice);
    }

}
