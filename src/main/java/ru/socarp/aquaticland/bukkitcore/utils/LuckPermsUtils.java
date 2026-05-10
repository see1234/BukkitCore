package ru.socarp.aquaticland.bukkitcore.utils;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public final class LuckPermsUtils {

    private LuckPermsUtils() {
    }

    private static LuckPerms api() {
        return LuckPermsProvider.get();
    }

    public static String getPrefix(Player player) {
        User user = api().getUserManager().getUser(player.getUniqueId());
        if (user == null) {
            return null;
        }

        String prefix = user.getCachedData().getMetaData().getPrefix();
        return prefix == null ? null : prefix.replace("&", "§");
    }

    public static String getPrefix(String name) {
        Player player = Bukkit.getPlayerExact(name);
        if (player == null) {
            return "§7";
        }
        return getPrefix(player);
    }

    public static String getSuffix(Player player) {
        User user = api().getUserManager().getUser(player.getUniqueId());
        if (user == null) {
            return null;
        }

        String suffix = user.getCachedData().getMetaData().getSuffix();
        return suffix == null ? null : suffix.replace("&", "§");
    }

    public static String getSuffix(String name) {
        Player player = Bukkit.getPlayerExact(name);
        if (player == null) {
            return "";
        }
        return getSuffix(player);
    }

    public static Group getGroup(Player player) {
        User user = api().getUserManager().getUser(player.getUniqueId());
        if (user == null) {
            return null;
        }

        return api().getGroupManager().getGroup(user.getPrimaryGroup());
    }

    public static Group getGroup(String name) {
        if (name.equalsIgnoreCase("console")) {
            return api().getGroupManager().getGroup("owner");
        }

        Player player = Bukkit.getPlayerExact(name);
        if (player == null) {
            return null;
        }

        return getGroup(player);
    }

    public static int getWeight(Player player) {
        Group group = getGroup(player);
        if (group == null) {
            return 0;
        }

        return group.getWeight().orElse(0);
    }

    public static int getWeight(String name) {
        if (name.equalsIgnoreCase("console")) {
            Group owner = api().getGroupManager().getGroup("owner");
            return owner == null ? 0 : owner.getWeight().orElse(0);
        }

        Player player = Bukkit.getPlayerExact(name);
        if (player == null) {
            return 800;
        }

        return getWeight(player);
    }
}