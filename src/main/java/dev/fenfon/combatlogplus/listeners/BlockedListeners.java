package dev.fenfon.combatlogplus.listeners;

import dev.fenfon.combatlogplus.managers.CombatManager;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import javax.swing.*;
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
        if (hasBypass(player)) return ;

        if (!combatManager.isInCombat(uuid)) return;

        if (config().getBoolean(path + "teleport")){

            if (combatManager.isInCombat(uuid)) {
                event.setCancelled(true);
            }


        }


    }
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = false)
    public void onChat(AsyncPlayerChatEvent event) {
        if (!checkEnabled()) return;
        Player player = event.getPlayer();

        UUID uuid = player.getUniqueId();
        if (hasBypass(player)) return ;

        if (!combatManager.isInCombat(uuid)) return;


        if (config().getBoolean(path + "chat")) {

            if (combatManager.isInCombat(uuid)) {
                event.setCancelled(true);
            }

        }

    }
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = false)
    public void eat(PlayerItemConsumeEvent event) {

        if (!checkEnabled()) return;

        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        if (hasBypass(player)) return ;

        if (!combatManager.isInCombat(uuid)) return;

        if (config().getBoolean(path + "eat")) {

            if (combatManager.isInCombat(uuid)) {
                event.setCancelled(true);
            }

        }

    }
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = false)
    public void onClick(PlayerInteractEvent event) {
        if (!checkEnabled()) return;
        Player player = event.getPlayer();

        UUID uuid = player.getUniqueId();
        if (hasBypass(player)) return ;

        if (!combatManager.isInCombat(uuid)) return;


        if (config().getBoolean(path + "elytra")) {

            ItemStack mainHand = player.getInventory().getItemInMainHand();
            ItemStack offHand = player.getInventory().getItemInOffHand();


            if (mainHand.getType() == Material.FIREWORK_ROCKET || offHand.getType() == Material.FIREWORK_ROCKET) {

                Action action = event.getAction();

                if (action == Action.RIGHT_CLICK_AIR) {

                    if (combatManager.isInCombat(uuid)) {

                        event.setCancelled(true);

                    }

                }



            }


        }


    }
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = false)
    public void onFlight(PlayerToggleFlightEvent event) {


        if (!checkEnabled()) return;
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        if (hasBypass(player)) return ;

        if (!combatManager.isInCombat(uuid)) return;

        if (config().getBoolean(path + "flight")) {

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

    private boolean hasBypass(Player player){

        return player.hasPermission("combatlogplus.bypass");

    }



}
