package dev.fenfon.combatlogplus.utils;

import org.bukkit.ChatColor;

public class ColorUtils {

    private ColorUtils() {

    }


    public static String color(String color) {

        return ChatColor.translateAlternateColorCodes('&', color);

    }

}
