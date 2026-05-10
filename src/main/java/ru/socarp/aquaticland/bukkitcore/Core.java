/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 *  org.bukkit.plugin.messaging.PluginMessageListener
 */
package ru.socarp.aquaticland.bukkitcore;

import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.messaging.PluginMessageListener;
import ru.socarp.aquaticland.bukkitcore.commands.ClearChatCommand;
import ru.socarp.aquaticland.bukkitcore.commands.DonateCommand;
import ru.socarp.aquaticland.bukkitcore.commands.HelpCommand;
import ru.socarp.aquaticland.bukkitcore.commands.MenuCommand;
import ru.socarp.aquaticland.bukkitcore.commands.PromocodeCommand;
import ru.socarp.aquaticland.bukkitcore.commands.YoutubeCommand;
import ru.socarp.aquaticland.bukkitcore.listeners.BukkitListener;
import ru.socarp.aquaticland.bukkitcore.objects.Menu;
import ru.socarp.aquaticland.bukkitcore.objects.Promocode;
import ru.socarp.aquaticland.bukkitcore.tasks.AutoMessagesTask;
import ru.socarp.aquaticland.bukkitcore.tasks.AutoRestartTask;
import ru.socarp.aquaticland.bukkitcore.tasks.CheckPromocodesTask;
import ru.socarp.aquaticland.bukkitcore.tasks.CleanerTask;
import ru.socarp.aquaticland.bukkitcore.utils.BungeeUtils;
import ru.socarp.aquaticland.bukkitcore.utils.ConfigUtils;

public class Core
extends JavaPlugin {
    private static Core core;
    public static boolean isLoaded;
    public static FileConfiguration CONFIG;
    public static FileConfiguration MENUS_CONFIG;
    public static FileConfiguration PROMOCODES_CONFIG;
    public static BukkitListener BUKKIT_LISTENER;

    public void onEnable() {
        core = this;
        isLoaded = false;
        this.saveDefaults();
        this.hookConfigs();
        BUKKIT_LISTENER = new BukkitListener(this);
        this.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
        this.getServer().getMessenger().registerIncomingPluginChannel((Plugin)this, "BungeeCord", (PluginMessageListener)new BungeeUtils());
        new ClearChatCommand(this).register();
        new DonateCommand(this).register();
        new HelpCommand(this).register();
        new MenuCommand(this).register();
        new PromocodeCommand(this).register();
        new YoutubeCommand(this).register();
        if (CONFIG.getStringList("auto-messages") != null) {
            int delay = CONFIG.getInt("auto-messages-delay");
            int autoMessagesDelay = delay == 0 ? 1200 : delay * 1200;
            new AutoMessagesTask().runTaskTimerAsynchronously((Plugin)this, autoMessagesDelay, autoMessagesDelay);
        }
        new AutoRestartTask().runTaskTimerAsynchronously((Plugin)this, 1200L, 1200L);
        new CheckPromocodesTask().runTaskTimerAsynchronously((Plugin)this, 100L, 100L);
        if (CONFIG.getBoolean("cleaner-enabled")) {
            new CleanerTask().runTaskTimer((Plugin)this, 20L, 1200L);
        }
        isLoaded = true;
        this.loadMenus();
        this.loadPromocodes();
    }

    public void onDisable() {
        isLoaded = false;
        Bukkit.shutdown();
    }

    private void saveDefaults() {
        this.saveDefaultConfig();
        ConfigUtils.saveDefaults("menus.yml");
        ConfigUtils.saveDefaults("promocodes.yml");
    }

    private void hookConfigs() {
        CONFIG = this.getConfig();
        MENUS_CONFIG = ConfigUtils.loadConfig(new File(this.getDataFolder(), "menus.yml"));
        PROMOCODES_CONFIG = ConfigUtils.loadConfig(new File(this.getDataFolder(), "promocodes.yml"));
    }

    private void loadMenus() {
        FileConfiguration section = MENUS_CONFIG;
        if (section != null && section.getKeys(false).size() > 0) {
            section.getKeys(false).forEach(arg_0 -> Core.lambda$0((ConfigurationSection)section, arg_0));
        }
    }

    public void reloadMenus() {
        MENUS_CONFIG = ConfigUtils.loadConfig(new File(this.getDataFolder(), "menus.yml"));
        this.loadMenus();
    }

    private void loadPromocodes() {
        FileConfiguration section = PROMOCODES_CONFIG;
        if (section != null && section.getKeys(false).size() > 0) {
            section.getKeys(false).forEach(arg_0 -> Core.lambda$1((ConfigurationSection)section, arg_0));
        }
    }

    public void reloadPromocodes() {
        PROMOCODES_CONFIG = ConfigUtils.loadConfig(new File(this.getDataFolder(), "promocodes.yml"));
        this.loadPromocodes();
    }

    public static Core getCore() {
        return core;
    }

    public boolean isLoaded() {
        return isLoaded;
    }

    private static /* synthetic */ void lambda$0(ConfigurationSection configurationSection, String key) {
        ConfigurationSection keySection = configurationSection.getConfigurationSection(key);
        new Menu(key, keySection);
    }

    private static /* synthetic */ void lambda$1(ConfigurationSection configurationSection, String key) {
        ConfigurationSection keySection = configurationSection.getConfigurationSection(key);
        Promocode promocode = new Promocode(key, keySection);
        promocode.checkTime();
    }
}

