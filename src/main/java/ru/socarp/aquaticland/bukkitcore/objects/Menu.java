/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.command.CommandSender
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package ru.socarp.aquaticland.bukkitcore.objects;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ru.socarp.aquaticland.bukkitcore.objects.MenuItem;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class Menu {
    public static Map<String, Menu> menus = new HashMap<String, Menu>();
    private String id;
    private String name;
    private int size;
    private short glassColor;
    private List<MenuItem> items;
    private String permission;

    public Menu(String id, ConfigurationSection section) {
        this.id = id;
        this.name = section.getString("name");
        this.size = section.getInt("size");
        this.glassColor = (short)section.getInt("glass-color");
        this.items = new ArrayList<MenuItem>();
        ConfigurationSection itemsSection = section.getConfigurationSection("items");
        if (itemsSection != null && itemsSection.getKeys(false).size() > 0) {
            itemsSection.getKeys(false).forEach(item -> {
                try {
                    this.items.add(new MenuItem(itemsSection.getConfigurationSection(item)));
                }
                catch (NullPointerException e) {
                    System.out.println("Error while loading menu item in menu " + id + " with item key " + item);
                }
            });
        }
        if (section.getString("permission") != null) {
            this.permission = section.getString("permission");
        }
        menus.put(id, this);
    }

    public static Menu getMenu(String id) {
        return menus.get(id);
    }

    public static Menu getMenuByName(String name) {
        for (Menu menu : menus.values()) {
            if (!menu.getName().equals(name)) continue;
            return menu;
        }
        return null;
    }

    public void open(Player player) {
        if (this.permission != null && !player.hasPermission(this.permission)) {
            MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0414\u0430\u043d\u043d\u043e\u0435 \u043c\u0435\u043d\u044e \u0432\u0430\u043c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u043e.");
            return;
        }
        Inventory inventory = Bukkit.createInventory(null, (int)this.size, (String)this.name);
        ItemStack blank = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta blankMeta = blank.getItemMeta();
        blankMeta.setDisplayName(" ");
        blank.setItemMeta(blankMeta);
        int i = 0;
        while (i < 54 && i != this.size) {
            if (i < 10 || i > this.size - 9 || i == 17 || i == 18 || i == 26 || i == 27 || i == 35 || i == 36 || i == 44 || i == 45) {
                inventory.setItem(i, blank);
            }
            ++i;
        }
        this.items.forEach(menuItem -> {
            if (menuItem.getPosition() < this.size) {
                inventory.setItem(menuItem.getPosition(), menuItem.getItemStack(player));
            } else {
                System.out.println("Error while opening menu for player " + player.getName() + " while setting item menu " + menuItem.getName() + " (position >= size) with menu id " + this.id);
            }
        });
        player.openInventory(inventory);
    }

    public MenuItem getMenuItem(int position) {
        for (MenuItem menuItem : this.items) {
            if (menuItem.getPosition() != position) continue;
            return menuItem;
        }
        return null;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getSize() {
        return this.size;
    }

    public short getGlassColor() {
        return this.glassColor;
    }

    public List<MenuItem> getItems() {
        return this.items;
    }

    public String getPermission() {
        return this.permission;
    }
}

