/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package ru.socarp.aquaticland.bukkitcore.utils;

import java.util.HashMap;
import java.util.Map;
import org.bukkit.entity.Player;

public class CooldownUtils {
    public static Map<Player, Map<String, Long>> cooldowns = new HashMap<Player, Map<String, Long>>();

    public static long checkCooldown(Player player, String cooldownName, long cooldownDelay) {
        if (!cooldowns.containsKey(player) || !cooldowns.get(player).containsKey(cooldownName)) {
            return 0L;
        }
        long remaining = cooldownDelay - (System.currentTimeMillis() - cooldowns.get(player).get(cooldownName)) / 1000L;
        if (remaining == 0L) {
            cooldowns.get(player).remove(cooldownName);
        }
        return remaining;
    }

    public static void addCooldown(Player player, String cooldownName) {
        Map<String, Long> currentCooldowns = new HashMap<String, Long>();
        if (cooldowns.get(player) != null) {
            currentCooldowns = cooldowns.get(player);
        }
        currentCooldowns.put(cooldownName, System.currentTimeMillis());
        cooldowns.put(player, currentCooldowns);
    }

    public static void removeCooldown(Player player, String cooldownName) {
        if (cooldowns.containsKey(player) || cooldowns.get(player).containsKey(cooldownName)) {
            cooldowns.get(player).remove(cooldownName);
        }
    }

    public static void removeAllCooldowns(Player player) {
        if (cooldowns.containsKey(player)) {
            cooldowns.remove(player);
        }
    }
}

