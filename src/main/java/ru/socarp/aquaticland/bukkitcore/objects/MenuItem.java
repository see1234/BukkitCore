/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package ru.socarp.aquaticland.bukkitcore.objects;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ru.socarp.aquaticland.bukkitcore.utils.BungeeUtils;

public class MenuItem {
    private Material material;
    private int amount;
    private int position;
    private String name;
    private List<String> lore;
    private boolean glowing;
    private String permission;
    private Sound clickSound;
    private String message;
    private String command;

    public MenuItem(ConfigurationSection section) {
        this.material = Material.valueOf((String)section.getString("material"));
        this.amount = section.getInt("amount");
        this.position = section.getInt("position");
        this.name = section.getString("name");
        if (section.getStringList("lore") != null && section.getStringList("lore").size() > 0) {
            this.lore = section.getStringList("lore");
        }
        this.glowing = section.getBoolean("glowing");
        if (section.getStringList("permission") != null) {
            this.permission = section.getString("permission");
        }
        if (section.getString("click-sound") != null) {
            this.clickSound = Sound.valueOf((String)section.getString("click-sound"));
        }
        if (section.getString("message") != null) {
            this.message = section.getString("message");
        }
        if (section.getString("command") != null) {
            this.command = section.getString("command");
        }
    }

    public ItemStack getItemStack(Player player) {
        ItemStack itemStack = new ItemStack(this.material, this.amount);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(this.name);
        if (this.lore != null) {
            ArrayList itemLore = new ArrayList();
            this.lore.forEach(string -> {
                if (string.startsWith("online:")) {
                    String[] servers = string.replace("online:", "").split(",");
                    int count = 0;
                    String[] stringArray = servers;
                    int n = servers.length;
                    int n2 = 0;
                    while (n2 < n) {
                        String server = stringArray[n2];
                        count += BungeeUtils.getServerOnline(server, player);
                        ++n2;
                    }
                    itemLore.add("\u00a7e\u041e\u043d\u043b\u0430\u0439\u043d: \u00a7a" + count);
                } else {
                    itemLore.add(string);
                }
            });
            if (this.glowing) {
                itemMeta.addEnchant(Enchantment.LUCK, 1, true);
            }
            itemMeta.setLore(itemLore);
        }
        itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_POTION_EFFECTS, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS});
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public Material getMaterial() {
        return this.material;
    }

    public int getAmount() {
        return this.amount;
    }

    public int getPosition() {
        return this.position;
    }

    public String getName() {
        return this.name;
    }

    public List<String> getLore() {
        return this.lore;
    }

    public boolean isGlowing() {
        return this.glowing;
    }

    public String getPermission() {
        return this.permission;
    }

    public Sound getClickSound() {
        return this.clickSound;
    }

    public String getMessage() {
        return this.message;
    }

    public String getCommand() {
        return this.command;
    }
}

