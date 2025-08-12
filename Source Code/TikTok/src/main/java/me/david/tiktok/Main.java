package me.david.tiktok;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.World;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import me.david.tiktok.commands.BorderCMD;
import me.david.tiktok.commands.StartCMD;
import me.david.tiktok.handlers.TikTokHandler;
import me.david.tiktok.listeners.ChunkLoadListener;
import me.david.tiktok.listeners.DeathListener;
import me.david.tiktok.listeners.EndermanListeners;
import me.david.tiktok.listeners.EntityCombustListener;
import me.david.tiktok.listeners.EntityDamageByEntityListener;
import me.david.tiktok.listeners.EntitySpawnListener;
import me.david.tiktok.listeners.ExplosionPrimeListener;
import me.david.tiktok.listeners.HungerListener;
import me.david.tiktok.listeners.PlayerJoinListener;
import me.david.tiktok.managers.BorderManager;
import me.david.tiktok.managers.DragonManager;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.KitManager;
import me.david.tiktok.managers.LocationManager;
import me.david.tiktok.managers.SoundsManager;
import me.david.tiktok.utils.Colorize;

public class Main extends JavaPlugin {

	private static Main instance;
	
	private TikTokHandler tiktokHandler;
	
	private LocationManager locationManager;
	private BorderManager borderManager;
	private KitManager kitManager;
	private SoundsManager soundsManager;
	private DragonManager dragonManager;
	private EntityManager entityManager;
	
	private DatagramSocket udpSocket;
	private final int PORT = 25565;
    private boolean running = true;
	
    @Override
    public void onEnable() {
    	instance = this;

    	
        this.locationManager = new LocationManager();
    	this.borderManager = new BorderManager();
        this.kitManager = new KitManager();
        this.soundsManager = new SoundsManager();
        this.dragonManager = new DragonManager();
        this.entityManager = new EntityManager();
    	
    	this.tiktokHandler = new TikTokHandler();
        
        registerListeners(	
			        		new PlayerJoinListener(),
			        		new EntitySpawnListener(),
			        		new DeathListener(),
			        		new EntityCombustListener(),
			        		new EndermanListeners(),
			        		new HungerListener(),
			        		new ChunkLoadListener(),
			        		new ExplosionPrimeListener(),
			        		new EntityDamageByEntityListener()
        				);

        getCommand("border").setExecutor(new BorderCMD());
        getCommand("start").setExecutor(new StartCMD());
        
        entityManager.clearLag();
                
        World world = getServer().getWorld("world");
        
        if (world != null) {
        	
            world.setTime(6000);
            world.setFullTime(6000);
            world.setWeatherDuration(0);
            world.setStorm(false);
            world.setThundering(false);

            world.setGameRule(GameRule.MOB_GRIEFING, false);
        	world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, true);
        	world.setGameRule(GameRule.DO_MOB_LOOT, false);
        	world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
        	world.setGameRule(GameRule.DO_WEATHER_CYCLE, false);
        }
        
        new BukkitRunnable() {
			
			@Override
			public void run() {
				startUDPListener();
			}
		}.runTaskLater(instance, 10L);
    }

    @Override
    public void onDisable() {
        running = false;
        closeUDPListener();
        instance = null;
    }
    
    private void startUDPListener() {
        new Thread(() -> {
            try {
                udpSocket = new DatagramSocket(PORT);
                Bukkit.broadcastMessage(Colorize.colorize("&aListening for TikTok events on UDP port " + PORT));

                while (running) {
                    byte[] buffer = new byte[1024];
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    udpSocket.receive(packet);

                    String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
                    tiktokHandler.processMessage(message);
                }
            } catch (Exception e) {
            	Bukkit.broadcastMessage(Colorize.colorize("&cUDP Listener Error: " + e.getMessage()));
            }
        }).start();
    }

    
    public void closeUDPListener() {
        if (udpSocket != null && !udpSocket.isClosed()) {
            udpSocket.close();
            Bukkit.broadcastMessage(Colorize.colorize("&cUDP listener socket closed."));
        }
    }
    
    private void registerListeners(Listener... listeners) {
        for (Listener listener : listeners) {
            Bukkit.getPluginManager().registerEvents(listener, this);
        }
    }
    
    public TikTokHandler getTiktokHandler() { return tiktokHandler; }
    public BorderManager getBorderManager() { return borderManager; }
    public KitManager getKitManager() { return kitManager; }
    public DragonManager getDragonManager() { return dragonManager; }
    public EntityManager getEntityManager() { return entityManager; }
    public LocationManager getLocationManager() { return locationManager; }
    public SoundsManager getSoundsManager() { return soundsManager; }
    
	public static Main getInstance() {
		return instance;
	}
}