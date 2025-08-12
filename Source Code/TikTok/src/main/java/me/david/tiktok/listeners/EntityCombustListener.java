package me.david.tiktok.listeners;

import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityCombustEvent;

public class EntityCombustListener implements Listener {

	@EventHandler
	public void on(EntityCombustEvent event) {
		if (event.getEntity() instanceof LivingEntity) {
			event.setCancelled(true);
        }
	}
}
