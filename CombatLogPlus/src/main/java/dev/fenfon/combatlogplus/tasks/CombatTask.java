package dev.fenfon.combatlogplus.tasks;

import dev.fenfon.combatlogplus.managers.CombatManager;
import dev.fenfon.combatlogplus.managers.Data;
import dev.fenfon.combatlogplus.managers.TimeGetter;
import dev.fenfon.combatlogplus.utils.ActionBar;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashSet;
import java.util.UUID;

public class CombatTask {

    private final CombatManager combatManager;
    private final Plugin plugin;
    private final TimeGetter timeGetter;

    private BukkitTask task;

    public CombatTask(CombatManager combatManager, Plugin plugin, TimeGetter timeGetter) {
        this.combatManager = combatManager;
        this.plugin = plugin;
        this.timeGetter = timeGetter;
    }

    public void start() {

        task = Bukkit.getScheduler().runTaskTimer(plugin, () -> {

            for (UUID uuid : new HashSet<>(combatManager.getPlayers())) {

                Player player = Bukkit.getPlayer(uuid);

                if (player == null) continue;

                int time = timeGetter.getTime(uuid);

                if (time <= 0) {
                    combatManager.removePlayer(uuid);
                    continue;
                }

                Data data = combatManager.getCombatData(uuid);

                UUID attackerUUID = data.getAttacker();
                Player attacker = Bukkit.getPlayer(attackerUUID);

                String attackerName = attacker != null
                        ? attacker.getName()
                        : "Unknown";

                if (plugin.getConfig().getBoolean("actionBar.enabled")) {
                    ActionBar.sendActionBar(player, plugin.getConfig().getString("actionBar.message")
                            .replace("<attacker>", attackerName)
                            .replace("<time>", String.valueOf(timeGetter.getTime(uuid))));
                }

            }

        }, 0L, 20L);
    }

    public void cancel() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }
}
