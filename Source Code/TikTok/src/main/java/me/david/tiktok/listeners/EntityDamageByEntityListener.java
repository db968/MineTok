package me.david.tiktok.listeners;

import org.bukkit.entity.Fireball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class EntityDamageByEntityListener implements Listener {

	@EventHandler
	public void onFireballHit(EntityDamageByEntityEvent event) {
	    if (event.getDamager() instanceof Fireball) {
	        Fireball fireball = (Fireball) event.getDamager();
	        
	        if (fireball.hasMetadata("custom_damage")) {
	            double customDamage = fireball.getMetadata("custom_damage").get(0).asDouble();
	            event.setDamage(customDamage);
	        }
	    }
	}
}
