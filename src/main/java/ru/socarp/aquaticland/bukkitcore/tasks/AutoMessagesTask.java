/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.scheduler.BukkitRunnable
 */
package ru.socarp.aquaticland.bukkitcore.tasks;

import java.util.List;
import org.bukkit.scheduler.BukkitRunnable;
import ru.socarp.aquaticland.bukkitcore.Core;
import ru.socarp.aquaticland.bukkitcore.utils.MessageUtils;

public class AutoMessagesTask
extends BukkitRunnable {
    private int count;
    private List<String> messages;
    boolean isLoaded = false;

    public void run() {
        if (!this.isLoaded) {
            this.init();
        }
        if (this.messages != null) {
            MessageUtils.broadcast(this.messages.get(this.count));
            if (++this.count == this.messages.size()) {
                this.count = 0;
            }
        }
    }

    private void init() {
        this.count = 0;
        List list = Core.CONFIG.getStringList("auto-messages");
        if (!list.isEmpty()) {
            this.messages = list;
        }
        this.isLoaded = true;
    }
}

