package me.david.tiktok.utils;

import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.ChatColor;

public class Colorize {
    
    public static String colorize(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public static List<String> colorize(List<String> messages) {
        return messages.stream()
                       .map(Colorize::colorize)
                       .collect(Collectors.toList());
    }
}