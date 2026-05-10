/*
 * Decompiled with CFR 0.152.
 */
package ru.socarp.aquaticland.bukkitcore.utils;

public class TimeUtils {
    public static String getDurationString(long l) {
        long hours = l / 3600L;
        long minutes = l % 3600L / 60L;
        long seconds = l % 60L;
        return String.valueOf(TimeUtils.twoDigitString(hours)) + " \u0447. " + TimeUtils.twoDigitString(minutes) + " \u043c\u0438\u043d. " + TimeUtils.twoDigitString(seconds) + " \u0441\u0435\u043a. ";
    }

    public static String getShortDurationString(long l) {
        long hours = l / 3600L;
        long minutes = l % 3600L / 60L;
        return String.valueOf(TimeUtils.twoDigitString(hours)) + " \u0447. " + TimeUtils.twoDigitString(minutes) + " \u043c\u0438\u043d. ";
    }

    public static String twoDigitString(long l) {
        if (l == 0L) {
            return "00";
        }
        if (l / 10L == 0L) {
            return "0" + l;
        }
        return String.valueOf(l);
    }
}

