/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang.math.NumberUtils
 *  org.bukkit.Bukkit
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.sqlite.util.StringUtils
 */
package ru.socarp.aquaticland.bukkitcore.commands;

import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.lang.math.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.sqlite.util.StringUtils;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.commands.BukkitCommand;
import ru.socarp.aquaticland.bukkitcore.enums.CommandType;
import ru.socarp.aquaticland.bukkitcore.objects.Promocode;
import ru.socarp.aquaticland.bukkitcore.utils.LuckPermsUtils;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;
import ru.socarp.aquaticland.bukkitcore.utils.TimeUtils;

public class PromocodeCommand
extends BukkitCommand {
    public PromocodeCommand(Core core) {
        super(core, CommandType.PLAYER, "promocode", 0, "", true, "code");
    }

    @Override
    public void onCheckedCommand(CommandSender commandSender, String[] args) {
        Player player = (Player)commandSender;
        switch (args.length) {
            case 1: {
                int currentWeight = LuckPermsUtils.getWeight(commandSender.getName());
                String id = args[0];
                if (id.equals("list")) {
                    if (currentWeight >= 700) {
                        MessageUtils.sendMessage((CommandSender)player, "\u00a7e\u0421\u043f\u0438\u0441\u043e\u043a \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u043e\u0432: ");
                        if (Promocode.promocodes.isEmpty()) {
                            MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u041d\u0430 \u0434\u0430\u043d\u043d\u044b\u0439 \u043c\u043e\u043c\u0435\u043d\u0442 \u043d\u0435\u0442 \u0430\u043a\u0442\u0438\u0432\u043d\u044b\u0445 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u043e\u0432.");
                            return;
                        }
                        Promocode.promocodes.values().stream().forEachOrdered(promocode -> {
                            MessageUtils.sendMessage(commandSender, "\u00a76==========");
                            MessageUtils.sendMessage(commandSender, "\u00a7eID: \u00a7a" + promocode.getId());
                            MessageUtils.sendMessage(commandSender, "\u00a7e\u041e\u0441\u0442\u0430\u043b\u043e\u0441\u044c \u0432\u0440\u0435\u043c\u0435\u043d\u0438: \u00a7a" + TimeUtils.getDurationString((long)(promocode.getDuration() * 60) - (System.currentTimeMillis() - promocode.getCreateTime()) / 1000L));
                            MessageUtils.sendMessage(commandSender, "\u00a7e\u041a\u043e\u043c\u0430\u043d\u0434\u044b: \u00a7a" + StringUtils.join(promocode.getCommands(), (String)"\u00a7a, "));
                            MessageUtils.sendMessage(commandSender, "\u00a7e\u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0439: \u00a7a" + promocode.getMaxUses());
                            MessageUtils.sendMessage(commandSender, "\u00a7e\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0439: \u00a7a" + promocode.getUsers().size());
                            MessageUtils.sendMessage(commandSender, "\u00a76==========");
                        });
                    } else {
                        MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0414\u0430\u043d\u043d\u0430\u044f \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0432\u0430\u043c \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430.");
                    }
                    return;
                }
                if (id.equals("reload")) {
                    if (currentWeight >= 700) {
                        Promocode.promocodes.clear();
                        this.core.reloadPromocodes();
                        MessageUtils.sendMessage(commandSender, "\u00a7a\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u043b\u0438 \u0432\u0441\u0435 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u044b.");
                    }
                    return;
                }
                if (Promocode.getPromocode(id) == null) {
                    MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0414\u0430\u043d\u043d\u044b\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
                    break;
                }
                Promocode promocode2 = Promocode.getPromocode(id);
                if (promocode2.isExpired()) {
                    MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0414\u0430\u043d\u043d\u044b\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 \u0438\u0441\u0442\u0451\u043a.");
                    return;
                }
                if (promocode2.getUsers().contains(player.getName())) {
                    MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0412\u044b \u0443\u0436\u0435 \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043b\u0438 \u0434\u0430\u043d\u043d\u044b\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434!");
                    return;
                }
                promocode2.getCommands().forEach(command -> {
                    boolean bl = Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), (String)command.replace("%player%", player.getName()));
                });
                if (promocode2.getUsers().size() < promocode2.getMaxUses()) {
                    promocode2.addUser(player.getName());
                    if (promocode2.getUsers().size() == promocode2.getMaxUses()) {
                        promocode2.remove();
                    }
                } else {
                    promocode2.remove();
                }
                MessageUtils.sendMessage((CommandSender)player, "\u00a7a\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043b\u0438 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434.");
                break;
            }
            case 2: {
                int currentWeight = LuckPermsUtils.getWeight(commandSender.getName());
                if (currentWeight < 700 || !args[0].equals("remove")) break;
                String promocodeId = args[1];
                if (Promocode.getPromocode(promocodeId) != null) {
                    Promocode promocode3 = Promocode.getPromocode(promocodeId);
                    promocode3.remove();
                    MessageUtils.sendMessage((CommandSender)player, "\u00a7e\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u00a7c\u0443\u0434\u0430\u043b\u0438\u043b\u0438 \u00a7e\u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 \u0441 id \u00a7a" + promocodeId);
                    break;
                }
                MessageUtils.sendMessage((CommandSender)player, "\u00a7c\u0414\u0430\u043d\u043d\u044b\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
                break;
            }
            default: {
                int currentWeight = LuckPermsUtils.getWeight(commandSender.getName());
                if (args.length >= 5) {
                    if (!args[0].equals("create") || currentWeight < 700) break;
                    String newPromocodeId = args[1];
                    if (!NumberUtils.isNumber((String)args[2])) {
                        MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u0430 \u0443\u043a\u0430\u0437\u0430\u043d\u0430 \u043d\u0435\u0432\u0435\u0440\u043d\u043e!");
                        return;
                    }
                    int duration = Integer.valueOf(args[2]);
                    if (duration <= 0) {
                        MessageUtils.sendMessage(commandSender, "\u00a7c\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u0430 \u0434\u043e\u043b\u0436\u043d\u0430 \u0431\u044b\u0442\u044c \u043e\u0442 1 \u043c\u0438\u043d\u0443\u0442\u044b!");
                        return;
                    }
                    if (!NumberUtils.isNumber((String)args[3])) {
                        MessageUtils.sendMessage(commandSender, "\u00a7c\u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u0430 \u0443\u043a\u0430\u0437\u0430\u043d\u043e \u043d\u0435\u0432\u0435\u0440\u043d\u043e!");
                        return;
                    }
                    int maxUses = Integer.valueOf(args[3]);
                    if (duration <= 0) {
                        MessageUtils.sendMessage(commandSender, "\u00a7c\u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u0430 \u0434\u043e\u043b\u0436\u043d\u0430 \u0431\u044b\u0442\u044c \u043e\u0442 1!");
                        return;
                    }
                    String promocodeCommandsString = ru.socarp.aquaticland.bukkitcore.utils.StringUtils.arrayToString(args, 4, args.length - 1);
                    ArrayList<String> promocodeCommands = new ArrayList<String>();
                    promocodeCommands.addAll(Arrays.asList(promocodeCommandsString.split("&&")));
                    new Promocode(newPromocodeId, promocodeCommands, System.currentTimeMillis(), duration, maxUses, new ArrayList<String>()).save();
                    MessageUtils.sendMessage((CommandSender)player, "\u00a7e\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u00a7a\u0441\u043e\u0437\u0434\u0430\u043b\u0438 \u00a7e\u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 \u0441 id \u00a7a" + newPromocodeId + "\u00a7e, \u0441 \u0434\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c\u044e \u00a7a" + duration + " \u00a7e\u043c\u0438\u043d\u0443\u0442, \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u044b\u043c \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e\u043c \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0439 \u00a7a" + maxUses + " \u00a7e\u0438 \u043a\u043e\u043c\u0430\u043d\u0434\u0430\u043c\u0438 \u00a7a" + promocodeCommandsString);
                    break;
                }
                if (currentWeight >= 700) {
                    MessageUtils.sendMessage(commandSender, "\u00a7c\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: ");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/promocode create <id> <\u0434\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u0430> <\u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e\u0435 \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0439> <\u043a\u043e\u043c\u0430\u043d\u0434\u044b (\u0447\u0435\u0440\u0435\u0437 &&)> - \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/promocode list - \u043f\u043e\u0441\u043c\u043e\u0442\u0440\u0435\u0442\u044c \u0441\u043f\u0438\u0441\u043e\u043a \u0432\u0441\u0435\u0445 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u043e\u0432 \u0441\u0435\u0440\u0432\u0435\u0440\u0430");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/promocode <id> - \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/promocode remove <id> - \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434");
                    MessageUtils.sendMessage(commandSender, "\u00a7c/promocode reload - \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u0432\u0441\u0435 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434\u044b \u044d\u0442\u043e\u0433\u043e \u0441\u0435\u0440\u0432\u0435\u0440\u0430");
                    break;
                }
                MessageUtils.sendMessage(commandSender, "\u00a7c\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: /promocode <id>");
            }
        }
    }
}

