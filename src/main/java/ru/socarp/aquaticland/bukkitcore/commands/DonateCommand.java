/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package ru.socarp.aquaticland.bukkitcore.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.commands.BukkitCommand;
import ru.socarp.aquaticland.bukkitcore.enums.CommandType;
import ru.socarp.aquaticland.bukkitcore.objects.Menu;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class DonateCommand
extends BukkitCommand {
    public DonateCommand(Core core) {
        super(core, CommandType.PLAYER, "d", 0, "", true);
    }

    @Override
    public void onCheckedCommand(CommandSender commandSender, String[] args) {
        if (Menu.getMenu(Core.CONFIG.getString("donate-menu")) != null) {
            Player player = (Player)commandSender;
            Menu.getMenu(Core.CONFIG.getString("donate-menu")).open(player);
        } else {
            MessageUtils.sendMessage(commandSender, "\u00a7c\u041c\u0435\u043d\u044e \u0434\u043e\u043d\u0430\u0442\u0430 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u043e! \u041e\u0431\u0440\u0430\u0442\u0438\u0442\u0435\u0441\u044c \u043a \u0430\u0434\u043c\u0438\u043d\u0438\u0441\u0442\u0440\u0430\u0442\u043e\u0440\u0443.");
        }
    }
}

