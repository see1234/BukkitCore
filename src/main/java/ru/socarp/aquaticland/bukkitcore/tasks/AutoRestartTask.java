package ru.socarp.aquaticland.bukkitcore.tasks;

import java.util.Arrays;
import java.util.List;
import org.bukkit.scheduler.BukkitRunnable;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;
import ru.socarp.aquaticland.bukkitcore.utils.ServerUtils;

public class AutoRestartTask
extends BukkitRunnable {
    private int count = 0;
    private List<Integer> notifies = Arrays.asList(1425, 1430, 1435, 1439);

    @Override
    public void run() {
        if (this.notifies.contains(++this.count)) {
            MessageUtils.broadcast("§cВнимание! Сервер перезагрузится через §a" + (1440 - this.count) + " §cминут!");
        }
        if (this.count == 1440) {
            MessageUtils.broadcast("§cВнимание! Сервер перезагружается!");
            ServerUtils.restart();
        }
    }
}

