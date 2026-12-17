package dev.fenfon.combatlogplus.commands;

import dev.fenfon.combatlogplus.utils.ColorUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

public class MainCommand implements CommandExecutor {

    private final Plugin plugin;
    public MainCommand(Plugin plugin) {
        this.plugin = plugin;
    }


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {


        if (!sender.hasPermission("combatlogplus.admin")) return true;


        if (args.length == 1) {

            String arg = args[0];
            if (arg.equalsIgnoreCase("reload")) {
                plugin.reloadConfig();
                sender.sendMessage(ColorUtils.color("CombatLogPlus has been reloaded!"));
            }

        }else {
            sender.sendMessage(ColorUtils.color("&aAuthor: &7fenfon"));
            sender.sendMessage(ColorUtils.color("&7/combatlogplus reload"));
        }


        return true;
    }
}
