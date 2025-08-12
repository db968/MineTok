package me.david.tiktok.managers;

import java.util.Random;
import java.util.function.Consumer;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import me.david.tiktok.Main;

public class EntityManager {

	private Main instance = Main.getInstance();
	private LocationManager locationManager = instance.getLocationManager();
	
	public void clearLag() {
    	for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (entity instanceof LivingEntity && !(entity instanceof Player)) {
                    entity.remove();
                } else if (entity instanceof Item || entity instanceof Projectile) {
                    entity.remove();
                }
            }
        }
    }
	
	public <T extends Mob> void spawnMob(Class<T> mobClass, String customName, int count, Player target, Consumer<T> mobSetup) {
        Bukkit.getScheduler().runTask(Main.getInstance(), () -> {
            if (target == null) return;

            World world = target.getWorld();
            Location playerLoc = target.getLocation();
            Location spawnLoc = new Location(world, playerLoc.getX() + 10, playerLoc.getY(), locationManager.getLocation().getZ());
            
            spawnLoc.setY(-60);

            if (count == 1) {
                spawnMobHelper(mobClass, world, spawnLoc, target, customName, mobSetup);
            } else {
                double angleStep = 360.0 / count;
                for (int i = 0; i < count; i++) {
                    double angle = Math.toRadians(i * angleStep);
                    double xOffset = Math.cos(angle);
                    double zOffset = Math.sin(angle);

                    Location newSpawnLoc = spawnLoc.clone().add(xOffset, 0, zOffset);
                    spawnMobHelper(mobClass, world, newSpawnLoc, target, customName, mobSetup);
                }
            }
        });
    }

	private <T extends Mob> void spawnMobHelper(Class<T> mobClass, World world, Location spawnLoc, Player target, String customName, Consumer<T> mobSetup) {
	    world.spawn(spawnLoc, mobClass, mob -> {
	        mob.setCustomName(ChatColor.RED + customName);
	        mob.setCustomNameVisible(true);

	        if (mob instanceof Mob) {
	            ((Mob) mob).setTarget(target);
	        }

	        Location mobLoc = mob.getLocation();
	        mobLoc.setDirection(target.getEyeLocation().toVector().subtract(mobLoc.toVector()));
	        mob.teleport(mobLoc);

	        mob.setMetadata("forcedSpawn", new FixedMetadataValue(Main.getInstance(), true));

	        mobSetup.accept(mob);
	    });
	}

	public void spawnTNTBomb(Player player, int c) {
	    World world = player.getWorld();
	    if (world == null) return;

	    new BukkitRunnable() {
	        int count = 0;
	        @Override
	        public void run() {
	            if (!player.isOnline() || count >= c) {
	                this.cancel();
	                return;
	            }

	            Location playerLoc = player.getLocation();
	            Location spawnLoc = playerLoc.clone();
	            
	            spawnLoc.setYaw(90);	            
	            spawnLoc = player.isSprinting() ? playerLoc.add(3, 3, 0) : playerLoc.add(1.5, 3, 0);
	            
	            TNTPrimed tnt = world.spawn(spawnLoc, TNTPrimed.class);
	            tnt.setFuseTicks(10);
	            tnt.setYield(0.3f);
	            world.playSound(spawnLoc, Sound.ENTITY_TNT_PRIMED, 1.0f, 1.0f);
	            
	            count++;
	        }
	    }.runTaskTimer(instance, 0L, 10L);
	}
	
	public void applyEffect(Player player, PotionEffectType effectType, int duration, int amplifier) {
	    PotionEffect currentEffect = player.getPotionEffect(effectType);
	    
	    if (currentEffect != null) {
	        int newDuration = currentEffect.getDuration() + duration * 20;
	        player.addPotionEffect(new PotionEffect(effectType, newDuration, amplifier, true));
	    } else {
	        player.addPotionEffect(new PotionEffect(effectType, duration * 20, amplifier, true));
	    }
	}
	
	private final Random random = new Random();

    public void launchRewardFireworks(Location location, int amount) {
        World world = location.getWorld();
        if (world == null) return;

        for (int i = 0; i < amount; i++) {
            Firework firework = world.spawn(location, Firework.class);
            FireworkMeta meta = firework.getFireworkMeta();
            
            meta.addEffect(FireworkEffect.builder()
                .withColor(randomColor())
                .withFade(randomColor())
                .with(randomType())
                .withTrail()
                .withFlicker()
                .build());
            
            meta.setPower(random.nextInt(3) + 2);
            firework.setFireworkMeta(meta);
        }
    }

    private Color randomColor() {
        Color[] colors = { Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.PURPLE, Color.ORANGE, Color.WHITE };
        return colors[random.nextInt(colors.length)];
    }

    private FireworkEffect.Type randomType() {
        FireworkEffect.Type[] types = FireworkEffect.Type.values();
        return types[random.nextInt(types.length)];
    }
}
