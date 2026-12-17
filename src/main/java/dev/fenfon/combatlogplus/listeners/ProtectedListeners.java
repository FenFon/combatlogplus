
package dev.fenfon.combatlogplus.listeners;

import dev.fenfon.combatlogplus.managers.CombatManager;
import dev.fenfon.combatlogplus.utils.ColorUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class ProtectedListeners implements Listener {

    private final Plugin plugin;
    private final CombatManager combatManager;

    public ProtectedListeners(Plugin plugin, CombatManager combatManager) {
        this.plugin = plugin;
        this.combatManager = combatManager;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {

        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        if (!combatManager.isInCombat(uuid)) return;
        if (player.hasPermission("combatlogplus.bypass")) return;

        var config = plugin.getConfig();

        if (!config.getBoolean("AllowedCommands.enabled")) {
            event.setCancelled(true);
            return;
        }

        String command = event.getMessage()
                .split(" ")[0]
                .toLowerCase();

        if (config.getStringList("AllowedCommands.allowed")
                .contains(command)) {
            return;
        }

        event.setCancelled(true);

        player.sendMessage(ColorUtils.color(
                config.getString("AllowedCommands.message")
        ));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {

        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        if (plugin.getConfig().getBoolean("features.killOnQuit")) {

            if (!combatManager.isInCombat(uuid)) return;

            player.setHealth(0.0);
        }
        combatManager.removePlayer(uuid);
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {

        Player victim = event.getEntity();

        combatManager.removePlayer(victim.getUniqueId());

        Player killer = victim.getKiller();

        if (killer == null) return;

        if (plugin.getConfig().getBoolean("features.resetAttackerHealth")) {
            killer.setHealth(killer.getMaxHealth());
        }

    }

}

