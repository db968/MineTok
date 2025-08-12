package me.david.tiktok.listeners;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ExplosionPrimeEvent;

public class ExplosionPrimeListener implements Listener {
		
	@EventHandler
	public void onTNTPrime(ExplosionPrimeEvent event) {
	    if (!(event.getEntity() instanceof TNTPrimed tnt)) {
	        return;
	    }

	    event.setCancelled(true);
	    Location loc = tnt.getLocation();
	    World world = loc.getWorld();

	    world.playSound(loc, Sound.ENTITY_GENERIC_EXPLODE, 2.0f, 1.0f);
	    world.playSound(loc, Sound.BLOCK_GRASS_BREAK, 2.0f, 0.5f);
	    world.playSound(loc, Sound.BLOCK_SAND_BREAK, 1.5f, 0.8f);

	    for (Entity entity : tnt.getNearbyEntities(4, 4, 4)) {
	        if (entity instanceof Player player) {
	            double damage = 1.2;
	            player.damage(damage);
	        }
	    }

	    tnt.remove();
	}
}
