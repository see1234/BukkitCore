/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandMap
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package ru.socarp.aquaticland.bukkitcore.commands;

import java.lang.reflect.Field;
import java.util.Arrays;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.commands.ReflectCommand;
import ru.socarp.aquaticland.bukkitcore.enums.CommandType;
import ru.socarp.aquaticland.bukkitcore.utils.LuckPermsUtils;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public abstract class BukkitCommand
implements CommandExecutor {
    protected Core core;
    protected CommandType commandType;
    protected String name;
    protected int weight;
    protected String perm;
    protected boolean enabled;
    protected String[] aliases;
    protected static CommandMap commandMap;

    public BukkitCommand(Core core, CommandType commandType, String name, int weight, String perm, boolean enabled) {
        this.core = core;
        this.commandType = commandType;
        this.name = name;
        this.weight = weight;
        this.perm = perm;
        this.enabled = enabled;
    }

    public BukkitCommand(Core core, CommandType commandType, String name, int weight, String perm, boolean enabled, String ... aliases) {
        this.core = core;
        this.commandType = commandType;
        this.name = name;
        this.weight = weight;
        this.perm = perm;
        this.enabled = enabled;
        this.aliases = aliases;
    }

    public void register() {
        ReflectCommand reflectCommand = new ReflectCommand(this.name);
        if (this.aliases != null) {
            reflectCommand.setAliases(Arrays.asList(this.aliases));
        }
        reflectCommand.setDescription("");
        reflectCommand.setUsage("");
        reflectCommand.setPermissionMessage("");
        this.getCommandMap().register("", (Command)reflectCommand);
        reflectCommand.setExecutor(this);
    }

    public boolean onCommand(CommandSender commandSender, Command command, String commandLabel, String[] args) {
        int currentWeight = LuckPermsUtils.getWeight(commandSender.getName());
        if (currentWeight < this.weight || currentWeight < 800 && !this.perm.isEmpty() && !commandSender.hasPermission(this.perm)) {
            MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0432\u0430\u043c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430.");
            return false;
        }
        if (!this.enabled) {
            MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u043e \u043e\u0442\u043a\u043b\u044e\u0447\u0435\u043d\u0430.");
            return false;
        }
        if (commandSender instanceof Player) {
            if (this.commandType == CommandType.CONSOLE) {
                MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0432 \u043a\u043e\u043d\u0441\u043e\u043b\u0438.");
                return false;
            }
        } else if (this.commandType == CommandType.PLAYER) {
            MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0438\u0433\u0440\u043e\u043a\u0430\u043c.");
            return false;
        }
        this.onCheckedCommand(commandSender, args);
        return true;
    }

    public abstract void onCheckedCommand(CommandSender var1, String[] var2);

    public CommandType getCommandType() {
        return this.commandType;
    }

    public int getWeight() {
        return this.weight;
    }

    public String getPerm() {
        return this.perm;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public CommandMap getCommandMap() {
        if (commandMap == null) {
            try {
                Field field = Bukkit.getServer().getClass().getDeclaredField("commandMap");
                field.setAccessible(true);
                commandMap = (CommandMap)field.get(Bukkit.getServer());
                return commandMap;
            }
            catch (IllegalAccessException illegalAccessException) {
            }
            catch (IllegalArgumentException illegalArgumentException) {
            }
            catch (NoSuchFieldException noSuchFieldException) {
            }
            catch (SecurityException securityException) {
                // empty catch block
            }
        }
        return commandMap;
    }
}

