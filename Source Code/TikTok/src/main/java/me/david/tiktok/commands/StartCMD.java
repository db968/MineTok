package me.david.tiktok.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import me.david.tiktok.Main;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.KitManager;
import me.david.tiktok.managers.LocationManager;
import me.david.tiktok.utils.Colorize;

public class StartCMD implements CommandExecutor {

	private Main instance = Main.getInstance();
	private EntityManager entityManager = instance.getEntityManager();
	private LocationManager locationManager = instance.getLocationManager();
	
	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		
		if (sender instanceof ConsoleCommandSender) {
			sender.sendMessage(Colorize.colorize("&cOnly players can use this command!"));
			return true;
		}
		
		Player p = (Player)sender;
		
		if (args.length != 0) {
			p.sendMessage(Colorize.colorize("&cUsage: /start"));
			return true;
		}
		
        entityManager.clearLag();

        p.teleport(locationManager.getLocation());
        
        KitManager.giveKit(p);
		return true;
	}
}
