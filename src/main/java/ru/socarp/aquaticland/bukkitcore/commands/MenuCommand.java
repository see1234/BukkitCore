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
import ru.socarp.aquaticland.bukkitcore.utils.LuckPermsUtils;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class MenuCommand
extends BukkitCommand {
    public MenuCommand(Core core) {
        super(core, CommandType.PLAYER, "menu", 0, "", true, "gui");
    }

    @Override
    public void onCheckedCommand(CommandSender commandSender, String[] args) {
        switch (args.length) {
            case 1: {
                int currentWeight = LuckPermsUtils.getWeight(commandSender.getName());
                if (currentWeight < 700) {
                    MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0432\u0430\u043c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430.");
                    break;
                }
                if (args[0].equals("list")) {
                    MessageUtils.sendMessage(commandSender, "\u00a7e\u0421\u043f\u0438\u0441\u043e\u043a \u043c\u0435\u043d\u044e: ");
                    if (Menu.menus.isEmpty()) {
                        MessageUtils.sendMessage(commandSender, "\u00a7c\u041d\u0430 \u044d\u0442\u043e\u043c \u0441\u0435\u0440\u0432\u0435\u0440\u0435 \u043f\u043e\u043a\u0430 \u0447\u0442\u043e \u043d\u0435\u0442 \u043c\u0435\u043d\u044e.");
                        return;
                    }
                    Menu.menus.keySet().forEach(menu -> MessageUtils.sendMessage(commandSender, "\u00a77- \u00a7a" + menu));
                    break;
                }
                if (!args[0].equals("reload")) break;
                Menu.menus.clear();
                this.core.reloadMenus();
                MessageUtils.sendMessage(commandSender, "\u00a7a\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u043b\u0438 \u0432\u0441\u0435 \u043c\u0435\u043d\u044e.");
                break;
            }
            case 2: {
                if (!args[0].equals("open")) break;
                String id = args[1];
                if (Menu.getMenu(id) != null) {
                    Player player = (Player)commandSender;
                    Menu.getMenu(id).open(player);
                    break;
                }
                MessageUtils.sendMessage(commandSender, "\u00a7c\u041c\u0435\u043d\u044e \u0441 \u0434\u0430\u043d\u043d\u044b\u043c id \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u043e.");
                break;
            }
            default: {
                int currentWeight = LuckPermsUtils.getWeight(commandSender.getName());
                if (currentWeight >= 700) {
                    MessageUtils.sendMessage(commandSender, "\u00a7c\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: ");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/menu list - \u043f\u043e\u0441\u043c\u043e\u0442\u0440\u0435\u0442\u044c \u0441\u043f\u0438\u0441\u043e\u043a \u0432\u0441\u0435\u0445 \u043c\u0435\u043d\u044e \u044d\u0442\u043e\u0433\u043e \u0441\u0435\u0440\u0432\u0435\u0440\u0430");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/menu open <id> - \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u043c\u0435\u043d\u044e");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/menu reload - \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u0432\u0441\u0435 \u043c\u0435\u043d\u044e \u044d\u0442\u043e\u0433\u043e \u0441\u0435\u0440\u0432\u0435\u0440\u0430");
                    break;
                }
                MessageUtils.sendMessage(commandSender, "\u00a7c\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: /menu open <id>");
            }
        }
    }
}

