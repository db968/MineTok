package me.david.tiktok.managers;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Phantom;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import me.david.tiktok.Main;

public class DragonManager {
    
	private static Main instance = Main.getInstance();
	private static LocationManager locationManager = instance.getLocationManager();
	
    public static void spawnDragonAndPhantoms(Player player) {
        World world = player.getWorld();
        Location playerLoc = player.getLocation();
        
        Location dragonLoc = new Location(world, playerLoc.getX() + 15, playerLoc.getY()+1, locationManager.getLocation().getZ());
        dragonLoc.setYaw(-90);
        
        EnderDragon dragon = (EnderDragon) world.spawnEntity(dragonLoc, EntityType.ENDER_DRAGON);
        dragon.setMetadata("forcedSpawn", new FixedMetadataValue(instance, true));
        dragon.setTarget(player);
        dragon.setCollidable(false);
        
        double radius = 3.0;
        double angleStep = 360.0 / 25;
        for (int i = 0; i < 25; i++) {
            double angle = Math.toRadians(i * angleStep);
            double xOffset = radius * Math.cos(angle);
            double zOffset = radius * Math.sin(angle);
            Location phantomLoc = dragonLoc.clone().add(xOffset, 0, zOffset);
            Phantom phantom = (Phantom) world.spawnEntity(phantomLoc, EntityType.PHANTOM);
            phantom.setMetadata("forcedSpawn", new FixedMetadataValue(instance, true));
            phantom.setCollidable(false);
            phantom.setAI(false);
            phantom.setInvulnerable(true);
            
            phantom.teleport(phantomLoc.setDirection(playerLoc.toVector().subtract(phantomLoc.toVector())));
        }
        
        new BukkitRunnable() {
            int count = 0;

            @Override
            public void run() {
                if (count >= 20 || dragon.isDead() || player.isDead()) {
                    this.cancel();
                    return;
                }

                Location dragonMouthLoc = dragon.getEyeLocation().subtract(5, 5, 0);
                Location currentPlayerLoc = player.getLocation();

                Fireball fireball = (Fireball) world.spawnEntity(dragonMouthLoc, EntityType.FIREBALL);
                fireball.setMetadata("forcedSpawn", new FixedMetadataValue(instance, true));
                
                if (hasGappleHealth(player)) {
                	fireball.setMetadata("custom_damage", new FixedMetadataValue(instance, 42));
                } else {
                	fireball.setMetadata("custom_damage", new FixedMetadataValue(instance, 26));
            	}

                fireball.setVelocity(currentPlayerLoc.toVector().subtract(dragonMouthLoc.toVector()).normalize().multiply(1.8));

                fireball.setYield(0);
                fireball.setIsIncendiary(false);

                count++;
            }
        }.runTaskTimer(instance, 0L, 2L);
    }
    
    private static boolean hasGappleHealth(Player player) {
        double totalHealth = player.getHealth() + player.getAbsorptionAmount();
        return totalHealth > 20.0;
    }

}