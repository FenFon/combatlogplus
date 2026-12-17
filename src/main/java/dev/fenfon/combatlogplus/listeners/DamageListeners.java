package dev.fenfon.combatlogplus.listeners;

import dev.fenfon.combatlogplus.managers.CombatManager;
import dev.fenfon.combatlogplus.managers.TimeGetter;
import dev.fenfon.combatlogplus.utils.ColorUtils;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class DamageListeners implements Listener {

    private final CombatManager combatManager;
    private final Plugin plugin;
    private final TimeGetter timeGetter;
    public DamageListeners(CombatManager combatManager, Plugin plugin, TimeGetter timeGetter) {
        this.combatManager = combatManager;
        this.plugin = plugin;
        this.timeGetter = timeGetter;
    }

    @EventHandler (priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent event) {

        if (!(event.getEntity() instanceof Player player)) return;

        Entity damager = event.getDamager();

        Player attacker = null;

        if (damager instanceof Player p) {
            attacker = p;
        } else if (damager instanceof Projectile projectile
                && projectile.getShooter() instanceof Player p) {
            attacker = p;
        }

        if (attacker == null) return;

        UUID uuid = player.getUniqueId();

        if (player.equals(attacker)) return;

        boolean playerIsCombat = combatManager.isInCombat(uuid);
        boolean attackerIsCombat = combatManager.isInCombat(attacker.getUniqueId());

        combatManager.addPlayer(uuid, attacker.getUniqueId());
        combatManager.addPlayer(attacker.getUniqueId(), uuid);


        if (!playerIsCombat && !attackerIsCombat) return;

        if (plugin.getConfig().getBoolean("chatMessage.enabled")) {
            if (!playerIsCombat) {
                player.sendMessage(ColorUtils.color(plugin.getConfig().getString("chatMessage.message")
                                .replace("<player>", attacker.getName())));
            }
            if (!attackerIsCombat) {
                attacker.sendMessage(ColorUtils.color(plugin.getConfig().getString("chatMessage.message")
                                .replace("<player>", player.getName())));
            }
        }



    }


}
