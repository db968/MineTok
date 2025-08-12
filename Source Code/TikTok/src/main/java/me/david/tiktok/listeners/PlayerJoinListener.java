package me.david.tiktok.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

	@EventHandler
	public void on(PlayerJoinEvent event) {
		
		event.setJoinMessage(null);
		
		Player player = event.getPlayer();
		player.setHealth(20.0D);
		player.setFoodLevel(20);
	}
}
