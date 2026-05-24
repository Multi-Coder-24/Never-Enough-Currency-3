package org.multicoder.nec3.util;

import java.math.RoundingMode;
import java.text.NumberFormat;

public class Formatting {
    public static NumberFormat FORMAT = NumberFormat.getNumberInstance();
    public static NumberFormat PRODUCT_FORMAT = NumberFormat.getNumberInstance();

    public static void Setup() {
        FORMAT.setMinimumFractionDigits(2);
        FORMAT.setMaximumFractionDigits(2);
        FORMAT.setRoundingMode(RoundingMode.HALF_UP);
        PRODUCT_FORMAT.setMinimumFractionDigits(2);
        PRODUCT_FORMAT.setMaximumFractionDigits(2);
        PRODUCT_FORMAT.setRoundingMode(RoundingMode.HALF_UP);
    }
    public static float Apply(float Input) {
        String V = FORMAT.format(Input);
        return Float.parseFloat(V);
    }
    public static float ApplyProduct(float Input) {
        String V = PRODUCT_FORMAT.format(Input);
        float RV = Float.parseFloat(V);
        V = FORMAT.format(RV);
        RV = Float.parseFloat(V);
        return RV;
    }
}
