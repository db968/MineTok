package me.david.tiktok.listeners;

import org.bukkit.Chunk;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.metadata.MetadataValue;

public class ChunkLoadListener implements Listener {

	@EventHandler
    public void onChunkLoad(ChunkLoadEvent event) {
        Chunk chunk = event.getChunk();

        for (Entity entity : chunk.getEntities()) {
            if (entity instanceof LivingEntity && !(entity instanceof Player)) {
                if (!hasForcedSpawn(entity)) {
                    entity.remove();
                }
            }

            if (entity instanceof Item || entity instanceof Projectile) {
                entity.remove();
            }
        }
    }

    private boolean hasForcedSpawn(Entity entity) {
        if (entity.hasMetadata("forcedSpawn")) {
            for (MetadataValue meta : entity.getMetadata("forcedSpawn")) {
                if (meta.asBoolean()) {
                    return true;
                }
            }
        }
        return false;
    }
}
