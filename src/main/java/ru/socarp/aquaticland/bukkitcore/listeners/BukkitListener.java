/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.AsyncPlayerPreLoginEvent
 *  org.bukkit.event.player.AsyncPlayerPreLoginEvent$Result
 *  org.bukkit.event.player.PlayerCommandPreprocessEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerKickEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.plugin.Plugin
 */
package ru.socarp.aquaticland.bukkitcore.listeners;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.objects.Menu;
import ru.socarp.aquaticland.bukkitcore.objects.MenuItem;
import ru.socarp.aquaticland.bukkitcore.utils.BungeeUtils;
import ru.socarp.aquaticland.bukkitcore.utils.CooldownUtils;
import ru.socarp.aquaticland.bukkitcore.utils.LuckPermsUtils;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;
import ru.socarp.aquaticland.bukkitcore.utils.ServerUtils;

public class BukkitListener
implements Listener {
    private Core core;
    private int chatRadius;

    public BukkitListener(Core core) {
        this.core = core;
        this.chatRadius = Core.CONFIG.getInt("chat-radius");
        core.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)core);
    }

    @EventHandler
    public void onAsyncPlayerPreLogin(AsyncPlayerPreLoginEvent event) {
        if (!this.core.isLoaded()) {
            event.disallow(AsyncPlayerPreLoginEvent.Result.KICK_FULL, "\u00a7c\u041f\u043e\u0434\u043e\u0436\u0434\u0438\u0442\u0435, \u0441\u0435\u0440\u0432\u0435\u0440 \u0437\u0430\u0433\u0440\u0443\u0436\u0430\u0435\u0442\u0441\u044f.");
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.setJoinMessage("");
        Player player = event.getPlayer();
        String prefix = LuckPermsUtils.getPrefix(player);
        player.setDisplayName(String.valueOf(prefix) + player.getName());
        int weight = LuckPermsUtils.getWeight(player);
        if (weight >= 50) {
            String suffix = "";
            if (LuckPermsUtils.getSuffix(player) != null && !LuckPermsUtils.getSuffix(player).equals("")) {
                suffix = " \u00a78[" + LuckPermsUtils.getSuffix(player) + "\u00a78]";
            }
            Bukkit.broadcastMessage((String)("\u00a78[\u00a7a+\u00a78] " + prefix + player.getName() + suffix));
        }
    }

    @EventHandler(priority=EventPriority.LOWEST, ignoreCancelled=false)
    public void onAsyncPlayerChat(AsyncPlayerChatEvent event) {
        Player player;
        int weight = LuckPermsUtils.getWeight(player = event.getPlayer());
        long delay = CooldownUtils.checkCooldown(player, "chat", weight < 40 ? 3 : 0);
        if (delay > 0L && weight < 700) {
            MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0412\u044b \u0434\u043e\u043b\u0436\u043d\u044b \u043f\u043e\u0434\u043e\u0436\u0434\u0430\u0442\u044c \u00a7e" + delay + " \u0441\u0435\u043a. \u00a7c\u043f\u0435\u0440\u0435\u0434 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0435\u0439 \u043e\u0442\u043f\u0440\u0430\u0432\u043a\u043e\u0439 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u044f \u0432 \u0447\u0430\u0442.");
            event.setCancelled(true);
            return;
        }
        String message = event.getMessage().trim().replaceAll("%", "");
        if (message.isEmpty()) {
            event.setCancelled(true);
            return;
        }
        boolean toGlobal = false;
        if (message.startsWith("!")) {
            message = message.substring(1, message.length());
            toGlobal = true;
            if (message.isEmpty()) {
                event.setCancelled(true);
                return;
            }
        }
        boolean useLocal = this.chatRadius > 0;
        String prefix = LuckPermsUtils.getPrefix(player);
        if (weight >= 60) {
            message = message.replace("&", "\u00a7");
        }
        String suffix = "";
        if (LuckPermsUtils.getSuffix(player) != null && !LuckPermsUtils.getSuffix(player).equals("")) {
            suffix = " \u00a78[" + LuckPermsUtils.getSuffix(player) + "\u00a78]";
        }
        message = String.valueOf(prefix) + player.getName() + suffix + "\u00a7r: " + message;
        String formattedMessage = useLocal ? (toGlobal ? "\u00a76[G] " + message : "\u00a7e[L] " + message) : message;
        event.setFormat(formattedMessage);
        if (useLocal && !toGlobal) {
            Bukkit.getOnlinePlayers().stream().filter(p -> !p.hasPermission("core.spychat") && (!p.getWorld().getName().equals(player.getWorld().getName()) || p.getLocation().distance(player.getLocation()) > (double)this.chatRadius)).forEachOrdered(p -> {
                boolean bl = event.getRecipients().remove(p);
            });
        }
        CooldownUtils.addCooldown(player, "chat");
    }

    @EventHandler
    public void onPlayerCommandPreprocess(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        int weight = LuckPermsUtils.getWeight(player);
        String message = event.getMessage().trim();
        if (weight < 700) {
            if (message.contains(":")) {
                event.setCancelled(true);
                MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0434\u0432\u043e\u0435\u0442\u043e\u0447\u0438\u0435 \u0432 \u043a\u043e\u043c\u0430\u043d\u0434\u0430\u0445.");
                return;
            }
            if (message.startsWith("/?") || message.startsWith("/plugins") || message.startsWith("/pl") && !message.startsWith("/plot") || message.startsWith("/bukkit") || message.startsWith("/icanhasbukkit") || message.startsWith("/version") || message.startsWith("/about") || message.startsWith("/reload") || message.startsWith("/rl") || message.startsWith("/me ") || message.startsWith("/w ") || message.startsWith("/tell") || message.startsWith("/msg") || message.startsWith("/minecraft") || message.startsWith("//calc") || message.startsWith("//solve")) {
                event.setCancelled(true);
                MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0432\u0430\u043c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430.");
            }
        } else if (message.startsWith("/restart") || message.startsWith("/stop")) {
            event.setCancelled(true);
            ServerUtils.restart();
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Inventory inventory = event.getInventory();
        String title = event.getView().getTitle();

        if (event.getCurrentItem() != null && title != null && Menu.getMenuByName(title) != null) {
            event.setCancelled(true);

            Menu menu = Menu.getMenuByName(title);
            if (menu.getMenuItem(event.getRawSlot()) != null) {
                if (event.getRawSlot() >= inventory.getSize()) {
                    return;
                }

                Player player = (Player) event.getWhoClicked();
                player.closeInventory();

                MenuItem menuItem = menu.getMenuItem(event.getRawSlot());
                if (menuItem.getPermission() != null && !player.hasPermission(menuItem.getPermission())) {
                    MessageUtils.sendMessage((CommandSender) player, "§cДанный предмет вам недоступен.");
                    return;
                }

                if (menuItem.getClickSound() != null) {
                    player.playSound(player.getEyeLocation(), menuItem.getClickSound(), 1.0f, 1.0f);
                }

                if (menuItem.getMessage() != null) {
                    MessageUtils.sendMessage((CommandSender) player, menuItem.getMessage());
                }

                if (menuItem.getCommand() != null) {
                    if (menuItem.getCommand().startsWith("server:")) {
                        String server = menuItem.getCommand().replace("server:", "");
                        BungeeUtils.sendToServer(player, server);
                    } else {
                        Bukkit.dispatchCommand((CommandSender) player, menuItem.getCommand());
                    }
                }
            }
        }
    }

    @EventHandler
    public void onPlayerKick(PlayerKickEvent event) {
        Player player = event.getPlayer();
        if (event.getReason().equals("\u00a7c\u0421\u0435\u0440\u0432\u0435\u0440 \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0430\u0435\u0442\u0441\u044f.")) {
            event.setCancelled(true);
            BungeeUtils.sendToServer(player, "hub");
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        event.setQuitMessage("");
        Player player = event.getPlayer();
        int weight = LuckPermsUtils.getWeight(player);
        if (weight >= 50) {
            String prefix = LuckPermsUtils.getPrefix(player);
            String suffix = "";
            if (LuckPermsUtils.getSuffix(player) != null && !LuckPermsUtils.getSuffix(player).equals("")) {
                suffix = " \u00a78[" + LuckPermsUtils.getSuffix(player) + "\u00a78]";
            }
            Bukkit.broadcastMessage((String)("\u00a78[\u00a7c-\u00a78] " + prefix + player.getName() + suffix));
        }
    }
}

