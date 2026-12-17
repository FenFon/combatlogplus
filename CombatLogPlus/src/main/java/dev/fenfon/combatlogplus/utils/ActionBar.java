package dev.fenfon.combatlogplus.utils;


import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class ActionBar {

    public ActionBar(Plugin plugin) {

    }



    public static void sendActionBar(Player player, String message) {

        if (player == null || !player.isOnline()) return;

        message = ColorUtils.color(message);

        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));


    }





}
