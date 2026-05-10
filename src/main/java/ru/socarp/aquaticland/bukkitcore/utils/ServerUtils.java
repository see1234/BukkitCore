/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package ru.socarp.aquaticland.bukkitcore.utils;

import java.util.ArrayList;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class ServerUtils {
    public static int getRealOnline() {
        int online = 0;
        ArrayList<String> ips = new ArrayList<String>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (ips.contains(player.getAddress().getHostName())) continue;
            ++online;
            ips.add(player.getAddress().getHostName());
        }
        return online;
    }

    public static void restart() {
        Bukkit.getOnlinePlayers().forEach(player -> MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0421\u0435\u0440\u0432\u0435\u0440 \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u0441\u044f \u0447\u0435\u0440\u0435\u0437 \u00a7a10 \u00a7c\u0441\u0435\u043a\u0443\u043d\u0434. \u0420\u0435\u043a\u043e\u043c\u0435\u043d\u0434\u0443\u0435\u043c \u043f\u043e\u043a\u0438\u043d\u0443\u0442\u044c \u0435\u0433\u043e \u0438 \u0432\u043e\u0439\u0442\u0438 \u0447\u0435\u0440\u0435\u0437 \u043c\u0438\u043d\u0443\u0442\u0443."));
        Core.isLoaded = false;
        Bukkit.getScheduler().runTaskLater((Plugin)Core.getCore(), () -> Bukkit.getOnlinePlayers().forEach(p -> p.kickPlayer("\u00a7c\u0421\u0435\u0440\u0432\u0435\u0440 \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0430\u0435\u0442\u0441\u044f.")), 200L);
        Bukkit.getScheduler().runTaskLater((Plugin)Core.getCore(), () -> Bukkit.shutdown(), 60L);
    }
}

