package net.midget807.disenchanted.util;

import java.awt.*;

public class DisenchantedUtil {
    public static int convertColorToHex(float r, float g, float b) {
        return (int) r << 16 | (int) g << 8 | (int) b;
    }
    public static float[] convertHexToColor(int color) {
        float r = (color >> 16 & 0xFF);
        float g = (color >> 8 & 0xFF);
        float b = (color & 0xFF);
        return new float[]{r, g, b};
    }
}
