/*
 * Decompiled with CFR 0.152.
 */
package ru.socarp.aquaticland.bukkitcore.utils;

public class StringUtils {
    public static String arrayToString(String[] strings, int start, int end) {
        StringBuilder stringBuilder = new StringBuilder();
        int i = start;
        while (i <= end) {
            stringBuilder.append(strings[i]).append(" ");
            ++i;
        }
        return stringBuilder.toString();
    }

    public static boolean isNumeric(String string) {
        return string.matches("-?\\d+(.\\d+)?");
    }

    public static String formatDouble(double d) {
        return String.format("%.2f", d).replace(",", ".");
    }

    public static String formatDoubleShortly(double d) {
        if (d < 10.0) {
            return String.format("%.2f", d).replace(",", ".");
        }
        if (d < 1000.0) {
            return String.format("%.0f", d).replace(",", ".");
        }
        if (d < 1000000.0) {
            return String.valueOf(String.format("%.0f", d / 1000.0).replace(",", ".")) + "K";
        }
        if (d < 1.0E9) {
            return String.valueOf(String.format("%.0f", d / 1000000.0).replace(",", ".")) + "M";
        }
        return String.valueOf(String.format("%.0f", d / 1.0E9).replace(",", ".")) + "B";
    }

    public static Double fixDouble(int i, double d) {
        return Double.valueOf(String.format("%." + i + "f", d).replace(",", "."));
    }
}

