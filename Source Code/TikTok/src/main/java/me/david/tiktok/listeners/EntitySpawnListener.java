package me.david.tiktok.listeners;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.scheduler.BukkitRunnable;
import me.david.tiktok.Main;
import me.david.tiktok.utils.MobUtils;

public class EntitySpawnListener implements Listener {

    private static Main instance = Main.getInstance();

    @EventHandler
    public void onEntitySpawn(EntitySpawnEvent event) {
        if (event.getEntity() instanceof LivingEntity && !(event.getEntity() instanceof Player)) {
            LivingEntity entity = (LivingEntity) event.getEntity();

            if (!MobUtils.isValidMob(entity.getType())) {
            	event.setCancelled(true);
            }
            
            new BukkitRunnable() {
                @Override
                public void run() {
                    if (!entity.hasMetadata("forcedSpawn")) {
                        entity.remove();
                    }
                }
            }.runTaskLater(instance, 0L);
        }
    }
}
