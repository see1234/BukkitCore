/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package ru.socarp.aquaticland.bukkitcore.utils;

import java.io.File;
import java.io.IOException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import ru.socarp.aquaticland.bukkitcore.Core;

public class ConfigUtils {
    public static FileConfiguration loadConfig(File file) {
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
        return yamlConfiguration;
    }

    public static void saveConfig(FileConfiguration config, String fileName) {
        try {
            config.save(new File(Core.getCore().getDataFolder(), fileName));
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static void saveDefaults(String fileName) {
        try {
            File file = new File(Core.getCore().getDataFolder(), fileName);
            if (!new File(Core.getCore().getDataFolder(), fileName).exists()) {
                file.createNewFile();
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }
}

