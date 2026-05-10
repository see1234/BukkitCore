/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 */
package ru.socarp.aquaticland.bukkitcore.objects;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.utils.ConfigUtils;

public class Promocode {
    public static Map<String, Promocode> promocodes = new HashMap<String, Promocode>();
    private String id;
    private List<String> commands;
    private long createTime;
    private int duration;
    private int maxUses;
    private List<String> users;

    public Promocode(String id, ConfigurationSection section) {
        this.id = id;
        this.commands = section.getStringList("commands");
        this.createTime = section.getLong("create-time");
        this.duration = section.getInt("duration");
        this.maxUses = section.getInt("max-uses");
        this.users = section.getStringList("users");
        promocodes.put(id, this);
    }

    public Promocode(String id, List<String> commands, long createTime, int duration, int maxUses, List<String> users) {
        this.id = id;
        this.commands = commands;
        this.createTime = createTime;
        this.duration = duration;
        this.maxUses = maxUses;
        this.users = users;
        promocodes.put(id, this);
    }

    public static Promocode getPromocode(String id) {
        return promocodes.get(id);
    }

    public void save() {
        ConfigurationSection section = Core.PROMOCODES_CONFIG.contains(this.id) ? Core.PROMOCODES_CONFIG.getConfigurationSection(this.id) : Core.PROMOCODES_CONFIG.createSection(this.id);
        section.set("commands", this.commands);
        section.set("create-time", (Object)this.createTime);
        section.set("duration", (Object)this.duration);
        section.set("max-uses", (Object)this.maxUses);
        section.set("users", this.users);
        ConfigUtils.saveConfig(Core.PROMOCODES_CONFIG, "promocodes.yml");
    }

    public void remove() {
        Core.PROMOCODES_CONFIG.set(this.id, null);
        ConfigUtils.saveConfig(Core.PROMOCODES_CONFIG, "promocodes.yml");
        promocodes.remove(this.id);
    }

    public void checkTime() {
        if (this.isExpired()) {
            this.remove();
        }
    }

    public boolean isExpired() {
        return (System.currentTimeMillis() - this.createTime) / 1000L > (long)(this.duration * 60);
    }

    public String getId() {
        return this.id;
    }

    public List<String> getCommands() {
        return this.commands;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getMaxUses() {
        return this.maxUses;
    }

    public List<String> getUsers() {
        return this.users;
    }

    public void addUser(String user) {
        this.users.add(user);
        this.save();
    }
}

