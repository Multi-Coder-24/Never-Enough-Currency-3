package org.multicoder.nec3.util;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StringIdentifiable;
import org.multicoder.nec3.init.NEC3Items;

public enum Denomination implements StringIdentifiable {
    PENNY("PENNY"),
    NICKEL("NICKEL"),
    DIME("DIME"),
    QUARTER("QUARTER"),
    ONE("ONE"),
    FIVE("FIVE"),
    TEN("TEN"),
    TWENTY("TWENTY"),
    FIFTY("FIFTY"),
    ONE_HUNDRED("ONE_HUNDRED"),
    FIVE_HUNDRED("FIVE_HUNDRED");

    private final String NAME;

    Denomination(String name) {
        this.NAME = name;
    }

    @Override
    public String asString() {
        return this.NAME;
    }

    public float getTotal(int amount) {
        switch (this) {
            case PENNY:
                return (0.01f * amount);
            case NICKEL:
                return (0.05f * amount);
            case DIME:
                return (0.1f * amount);
            case QUARTER:
                return (0.25f * amount);
            case ONE:
                return (1.00f * amount);
            case FIVE:
                return (5.00f * amount);
            case TEN:
                return (10.00f * amount);
            case FIFTY:
                return (50.00f * amount);
            case ONE_HUNDRED:
                return (100.00f * amount);
            case FIVE_HUNDRED:
                return (500.00f * amount);
        }
        return 0;
    }
    public ItemStack getWithdraw(int amount) {
        switch (this) {
            case PENNY:
                return new ItemStack(NEC3Items.COIN_1, amount);
            case NICKEL:
                return new ItemStack(NEC3Items.COIN_5, amount);
            case DIME:
                return new ItemStack(NEC3Items.NOTE_20, amount);
            case QUARTER:
                return new ItemStack(NEC3Items.COIN_25, amount);
            case ONE:
                return new ItemStack(NEC3Items.NOTE_1, amount);
            case FIVE:
                return new ItemStack(NEC3Items.NOTE_5, amount);
            case TEN:
                return new ItemStack(NEC3Items.NOTE_10, amount);
            case TWENTY:
                return new ItemStack(NEC3Items.NOTE_20, amount);
            case FIFTY:
                return new ItemStack(NEC3Items.NOTE_50, amount);
            case ONE_HUNDRED:
                return new ItemStack(NEC3Items.NOTE_100, amount);
            case FIVE_HUNDRED:
                return new ItemStack(NEC3Items.NOTE_500, amount);
        }
        return ItemStack.EMPTY;
    }
    public static Denomination getDenomination(ItemStack itemStack) {
        Item item = itemStack.getItem();
        if(item.equals(NEC3Items.COIN_1)) {
            return PENNY;
        }
        else if(item.equals(NEC3Items.COIN_5)) {
            return NICKEL;
        }
        else if(item.equals(NEC3Items.COIN_10)) {
            return DIME;
        }
        else if(item.equals(NEC3Items.COIN_25)) {
            return QUARTER;
        }
        else if(item.equals(NEC3Items.NOTE_1)) {
            return ONE;
        }
        else if(item.equals(NEC3Items.NOTE_5)) {
            return FIVE;
        }
        else if(item.equals(NEC3Items.NOTE_10)) {
            return TEN;
        }
        else if(item.equals(NEC3Items.NOTE_20)) {
            return TWENTY;
        }
        else if(item.equals(NEC3Items.NOTE_50)) {
            return FIFTY;
        }
        else if(item.equals(NEC3Items.NOTE_100)) {
            return ONE_HUNDRED;
        }
        else if(item.equals(NEC3Items.NOTE_500)) {
            return FIVE_HUNDRED;
        }
        return null;
    }
}


