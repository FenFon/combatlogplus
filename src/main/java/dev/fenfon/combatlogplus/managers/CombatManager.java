package dev.fenfon.combatlogplus.managers;

import dev.fenfon.combatlogplus.tasks.Tasks;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class CombatManager {

    private final Map<UUID, Data> combatPlayers = new HashMap<>();
    private final Plugin plugin;
    private final Tasks tasks;


    public CombatManager(Plugin plugin, Tasks tasks) {

        this.plugin = plugin;
        this.tasks = tasks;

    }

    public void addPlayer(UUID uuid, UUID attacker) {

        if (tasks.disabledWorlds(Bukkit.getPlayer(uuid))) return;

        long seconds = plugin.getConfig().getInt("CombatTime");

        long endTime = System.currentTimeMillis() + (seconds * 1000);

        combatPlayers.put(uuid, new Data(attacker, endTime));
    }

    public long getRemainingTime(UUID uuid) {
        Data data = combatPlayers.get(uuid);

        if (data == null) {
            return 0;
        }

        return Math.max(0, data.getTime() - System.currentTimeMillis());
    }

    public boolean isInCombat(UUID uuid) {
        return getRemainingTime(uuid) > 0;
    }

    public void removePlayer(UUID uuid) {
        combatPlayers.remove(uuid);
    }

    public Set<UUID> getPlayers() {
        return combatPlayers.keySet();
    }

    public Data getCombatData(UUID uuid) {
        return combatPlayers.get(uuid);
    }



}
