
package dev.fenfon.combatlogplus.tasks;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.List;

public class Tasks {

    private final Plugin plugin;

    public Tasks(Plugin plugin) {
        this.plugin = plugin;
    }

    private FileConfiguration config() {
        return plugin.getConfig();
    }

    public boolean disabledWorldEnabled() {
        return config().getBoolean("features.disabled-worlds.enabled");
    }

    public List<String> worlds() {
        return config().getStringList("features.disabled-worlds.worlds");
    }

    public boolean disabledWorlds(Player player) {

        if (!disabledWorldEnabled()) {
            return false;
        }

        return !worlds().contains(player.getWorld().getName());
    }
}
