/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.ByteArrayDataInput
 *  com.google.common.io.ByteArrayDataOutput
 *  com.google.common.io.ByteStreams
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.messaging.PluginMessageListener
 */
package ru.socarp.aquaticland.bukkitcore.utils;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.messaging.PluginMessageListener;
import ru.socarp.aquaticland.bukkitcore.Core;

public class BungeeUtils
implements PluginMessageListener {
    public static Map<String, Integer> serversOnline = new HashMap<String, Integer>();
    public static List<String> serversInCooldown = new ArrayList<String>();

    public static void sendToServer(Player player, String serverName) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("Connect");
        out.writeUTF(serverName);
        player.sendPluginMessage((Plugin)Core.getCore(), "BungeeCord", out.toByteArray());
    }

    public static int getServerOnline(String serverName, Player player) {
        int count = 0;
        if (serversOnline.containsKey(serverName)) {
            count += serversOnline.get(serverName).intValue();
            if (!serversInCooldown.contains(serverName)) {
                BungeeUtils.requestPlayersCount(serverName, player);
            }
        } else {
            BungeeUtils.requestPlayersCount(serverName, player);
        }
        return count;
    }

    public static void requestPlayersCount(String serverName, Player player) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("PlayerCount");
        out.writeUTF(serverName);
        player.sendPluginMessage((Plugin)Core.getCore(), "BungeeCord", out.toByteArray());
    }

    public void onPluginMessageReceived(String string, Player player, byte[] message) {
        if (!string.equals("BungeeCord")) {
            return;
        }
        ByteArrayDataInput in = ByteStreams.newDataInput((byte[])message);
        String subchannel = in.readUTF();
        if (subchannel.equals("PlayerCount")) {
            String server = in.readUTF();
            int playersCount = in.readInt();
            serversOnline.put(server, playersCount);
            serversInCooldown.add(server);
            Bukkit.getScheduler().runTaskLater((Plugin)Core.getCore(), () -> {
                boolean bl = serversInCooldown.remove(server);
            }, 20L);
        }
    }
}

