package dev.fenfon.combatlogplus;

import dev.fenfon.combatlogplus.commands.MainCommand;
import dev.fenfon.combatlogplus.listeners.BlockedListeners;
import dev.fenfon.combatlogplus.listeners.DamageListeners;
import dev.fenfon.combatlogplus.listeners.ProtectedListeners;
import dev.fenfon.combatlogplus.managers.CombatManager;
import dev.fenfon.combatlogplus.managers.TimeGetter;
import dev.fenfon.combatlogplus.tasks.CombatTask;
import dev.fenfon.combatlogplus.tasks.Tasks;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {



    private final Tasks tasks = new Tasks(this);
    private final CombatManager combatManager = new CombatManager(this, tasks);
    private final TimeGetter timeGetter = new TimeGetter(combatManager);
    private final CombatTask combatTask = new CombatTask(combatManager, this, timeGetter);

    @Override
    public void onEnable() {

        getLogger().info("CombatLogPlus enabled!");

        saveDefaultConfig();
        reloadConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();

        combatTask.start();

        Bukkit.getPluginManager().registerEvents(new DamageListeners(combatManager, this, timeGetter), this);
        Bukkit.getPluginManager().registerEvents(new ProtectedListeners(this, combatManager), this);
        Bukkit.getPluginManager().registerEvents(new BlockedListeners(this, combatManager), this);


        getCommand("combatlogplus").setExecutor(new MainCommand(this));


    }


    @Override
    public void onDisable() {

        getLogger().info("CombatLogPlus disabled!");
        combatTask.cancel();

    }

}