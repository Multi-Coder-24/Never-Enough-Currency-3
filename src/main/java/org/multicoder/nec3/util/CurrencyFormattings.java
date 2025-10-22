package org.multicoder.nec3.util;

import java.math.RoundingMode;
import java.text.NumberFormat;

public class CurrencyFormattings {
    public static NumberFormat FORMAT = NumberFormat.getNumberInstance();
    static {
        FORMAT.setMaximumFractionDigits(2);
        FORMAT.setMinimumFractionDigits(2);
        FORMAT.setRoundingMode(RoundingMode.UP);
    }
    public static float ApplyFormatting(float Amount){
        String formattedAmount = FORMAT.format(Amount);
        return Float.parseFloat(formattedAmount);
    }
}
