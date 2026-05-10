/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 */
package ru.socarp.aquaticland.bukkitcore.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.commands.BukkitCommand;
import ru.socarp.aquaticland.bukkitcore.enums.CommandType;
import ru.socarp.aquaticland.bukkitcore.utils.LuckPermsUtils;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class ClearChatCommand
extends BukkitCommand {
    public ClearChatCommand(Core core) {
        super(core, CommandType.ALL, "clearchat", 450, "", true, "cc");
    }

    @Override
    public void onCheckedCommand(CommandSender commandSender, String[] args) {
        int i = 0;
        while (i < 100) {
            Bukkit.broadcastMessage((String)"");
            ++i;
        }
        MessageUtils.broadcast(String.valueOf(LuckPermsUtils.getPrefix(commandSender.getName())) + commandSender.getName() + " \u00a7a\u043e\u0447\u0438\u0441\u0442\u0438\u043b \u0447\u0430\u0442.");
    }
}

