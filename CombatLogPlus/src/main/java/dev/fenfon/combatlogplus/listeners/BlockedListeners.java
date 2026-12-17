package dev.fenfon.combatlogplus.listeners;

import dev.fenfon.combatlogplus.managers.CombatManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class BlockedListeners implements Listener {

    private final Plugin plugin;
    private final CombatManager combatManager;
    String path = "features.blocked-events";
    public BlockedListeners(Plugin plugin,CombatManager combatManager) {
        this.plugin = plugin;
        this.combatManager = combatManager;
    }

    @EventHandler
    public void onTeleport(PlayerTeleportEvent event) {

        if (!checkEnabled()) return;

        Player player = event.getPlayer();

        UUID uuid = player.getUniqueId();

        if (!combatManager.isInCombat(uuid)) return;

        if (config().getBoolean(path + "teleport")){

            if (combatManager.isInCombat(uuid)) {
                event.setCancelled(true);
            }


        }


    }

    


    private boolean checkEnabled(){

        return config().getBoolean("features.blocked-events.enabled");

    }

    private FileConfiguration config() {
        return plugin.getConfig();
    }



}
