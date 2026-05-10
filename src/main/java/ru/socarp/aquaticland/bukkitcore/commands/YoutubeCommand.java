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

public class YoutubeCommand
extends BukkitCommand {
    public YoutubeCommand(Core core) {
        super(core, CommandType.PLAYER, "youtube", 0, "", true, "yt");
    }

    @Override
    public void onCheckedCommand(CommandSender commandSender, String[] args) {
        if (Menu.getMenu("youtube") != null) {
            Player player = (Player)commandSender;
            Menu.getMenu("youtube").open(player);
        } else {
            MessageUtils.sendMessage(commandSender, "\u00a7c\u041c\u0435\u043d\u044e \u0441 \u0438\u043d\u0444\u043e\u0440\u043c\u0430\u0446\u0438\u0435\u0439 \u043e \u043f\u043e\u043b\u0443\u0447\u0435\u043d\u0438\u0438 YouTube-\u0441\u0442\u0430\u0442\u0443\u0441\u0430 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u043e! \u041e\u0431\u0440\u0430\u0442\u0438\u0442\u0435\u0441\u044c \u043a \u0430\u0434\u043c\u0438\u043d\u0438\u0441\u0442\u0440\u0430\u0442\u043e\u0440\u0443.");
        }
    }
}

