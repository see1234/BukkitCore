/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandSender
 */
package ru.socarp.aquaticland.bukkitcore.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import ru.socarp.aquaticland.bukkitcore.commands.BukkitCommand;

class ReflectCommand
extends Command {
    private BukkitCommand bukkitCommand = null;

    protected ReflectCommand(String command) {
        super(command);
    }

    public void setExecutor(BukkitCommand bukkitCommand) {
        this.bukkitCommand = bukkitCommand;
    }

    public boolean execute(CommandSender commandSender, String commandLabel, String[] args) {
        return this.bukkitCommand != null && this.bukkitCommand.onCommand(commandSender, this, commandLabel, args);
    }
}

