/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.EntityType
 *  org.bukkit.scheduler.BukkitRunnable
 */
package ru.socarp.aquaticland.bukkitcore.tasks;

import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.scheduler.BukkitRunnable;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class CleanerTask
extends BukkitRunnable {
    private int count = 0;

    public void run() {
        if (++this.count == 12) {
            MessageUtils.broadcast("\u00a7e\u0412\u043d\u0438\u043c\u0430\u043d\u0438\u0435! \u0412\u0441\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u0441 \u0437\u0435\u043c\u043b\u0438 \u0431\u0443\u0434\u0443\u0442 \u0443\u0434\u0430\u043b\u0435\u043d\u044b \u0447\u0435\u0440\u0435\u0437 \u00a7a3 \u00a7e\u043c\u0438\u043d\u0443\u0442\u044b.");
        }
        if (this.count == 14) {
            MessageUtils.broadcast("\u00a7e\u0412\u043d\u0438\u043c\u0430\u043d\u0438\u0435! \u0412\u0441\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u0441 \u0437\u0435\u043c\u043b\u0438 \u0431\u0443\u0434\u0443\u0442 \u0443\u0434\u0430\u043b\u0435\u043d\u044b \u0447\u0435\u0440\u0435\u0437 \u00a7a1 \u00a7e\u043c\u0438\u043d\u0443\u0442\u0443.");
        }
        if (this.count == 15) {
            Bukkit.getWorlds().forEach(world -> world.getEntities().stream().filter(entity -> entity.getType() == EntityType.DROPPED_ITEM).forEachOrdered(entity -> entity.remove()));
            MessageUtils.broadcast("\u00a7c\u0412\u043d\u0438\u043c\u0430\u043d\u0438\u0435! \u0412\u0441\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u0441 \u0437\u0435\u043c\u043b\u0438 \u0431\u044b\u043b\u0438 \u0443\u0434\u0430\u043b\u0435\u043d\u044b.");
            this.count = 0;
            System.gc();
            System.runFinalization();
        }
    }
}

