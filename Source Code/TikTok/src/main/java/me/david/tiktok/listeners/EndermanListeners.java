package me.david.tiktok.listeners;

import org.bukkit.entity.Enderman;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.EntityTeleportEvent;

public class EndermanListeners implements Listener {

	@EventHandler
	public void onEndermanTeleport(EntityTeleportEvent event) {
	    if (event.getEntity() instanceof Enderman) {
	        event.setCancelled(true);
	    }
	}
	
	@EventHandler
	public void onEndermanDamage(EntityDamageEvent event) {
	    if (event.getEntity() instanceof Enderman) {
	        if (event.getCause() == EntityDamageEvent.DamageCause.PROJECTILE ||
	            event.getCause() == EntityDamageEvent.DamageCause.DROWNING) {
	            event.setCancelled(true);
	        }
	    }
	}
	
	@EventHandler
	public void onEndermanTarget(EntityTargetEvent event) {
	    if (event.getEntity() instanceof Enderman) {
	        event.setCancelled(false);
	    }
	}
}
