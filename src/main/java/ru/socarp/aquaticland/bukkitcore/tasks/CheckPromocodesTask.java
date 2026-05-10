/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.scheduler.BukkitRunnable
 */
package ru.socarp.aquaticland.bukkitcore.tasks;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.scheduler.BukkitRunnable;
import ru.socarp.aquaticland.bukkitcore.objects.Promocode;

public class CheckPromocodesTask
extends BukkitRunnable {
    List<String> promocodesToRemove = new ArrayList<String>();

    public void run() {
        Promocode.promocodes.values().stream().filter(promocode -> promocode.isExpired()).forEachOrdered(promocode -> {
            boolean bl = this.promocodesToRemove.add(promocode.getId());
        });
        this.promocodesToRemove.forEach(id -> {
            if (Promocode.getPromocode(id) != null) {
                Promocode promocode = Promocode.getPromocode(id);
                promocode.remove();
            }
        });
        this.promocodesToRemove.clear();
    }
}

