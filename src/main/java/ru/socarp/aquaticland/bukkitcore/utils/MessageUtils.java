/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 */
package ru.socarp.aquaticland.bukkitcore.utils;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class MessageUtils {
    public static void sendMessage(CommandSender commandSender, String message) {
        commandSender.sendMessage("\u00a78[\u00a76BossFight\u00a78] \u00a7f" + message);
    }

    public static void sendMessage(String name, String message) {
        if (Bukkit.getPlayer((String)name) != null) {
            Bukkit.getPlayer((String)name).sendMessage("\u00a78[\u00a76BossFight\u00a78] \u00a7f" + message);
        }
    }

    public static void broadcast(String message) {
        Bukkit.broadcastMessage((String)("\u00a78[\u00a76BossFight\u00a78] \u00a7f" + message));
    }
}

