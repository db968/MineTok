package me.david.tiktok.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import me.david.tiktok.managers.BorderManager;
import me.david.tiktok.utils.Colorize;

public class BorderCMD implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(Colorize.colorize("&cOnly players can use this command."));
            return true;
        }

        if (args.length != 2) {
            sender.sendMessage(Colorize.colorize("&cUsage: /border <startX> <endX>"));
            return true;
        }

        try {
            int startX = Integer.parseInt(args[0]);
            int endX = Integer.parseInt(args[1]);

            BorderManager.createBorder(startX, endX);
            sender.sendMessage(Colorize.colorize("&aBorder generation started from X: " + startX + " to X: " + endX));
        } catch (NumberFormatException e) {
            sender.sendMessage(Colorize.colorize("&cInvalid number format! Use integers for startX and endX."));
        }

        return true;
    }
}
