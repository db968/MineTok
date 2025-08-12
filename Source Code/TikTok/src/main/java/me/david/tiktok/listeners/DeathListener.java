package me.david.tiktok.listeners;

import java.util.Random;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.potion.PotionEffect;

import me.david.tiktok.Main;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.KitManager;
import me.david.tiktok.managers.LocationManager;
import me.david.tiktok.utils.Colorize;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class DeathListener implements Listener {

    private Main instance = Main.getInstance();
    private EntityManager entityManager = instance.getEntityManager();
    private LocationManager locationManager = instance.getLocationManager();
        
    private String[] titles = {
            "&c💀 Try to kill me again… I’m still standing! 😈",
            "&a🔥 You almost had me… try again to finish the job! 💥",
            "&b🎯 Think you can take me down again? I’m ready for round two! 💣",
            "&e💥 Not done yet… who’s brave enough to try again? 😜",
            "&a🔥 Can’t stop me yet… try your best to take me down again! 💀",
            "&c💀 You think you can kill me now? Try me again! 💥",
            "&9🎯 Try to finish what you started… I’m still here! 😈",
            "&d💀 Think I’m finished? Try to kill me again! 💣",
            "&a🔥 Almost had me, but not quite… who’ll finish the job? 😏",
            "&2💥 Still standing… think you can take me down? 💀"
        };
    
    private String lastSentMessage = "";

    @EventHandler
    public void on(PlayerDeathEvent event) {
        Player player = event.getEntity();
        
        Bukkit.getScheduler().runTask(instance, () -> {
            player.spigot().respawn();
            player.teleport(locationManager.getLocation());
            KitManager.giveKit(player);
            player.setHealth(player.getMaxHealth());
            player.setFoodLevel(20);
            player.setSaturation(5.0f);
            player.setFireTicks(0);
                        
            for (PotionEffect effect : player.getActivePotionEffects()) {
                if (effect != null) {
                	player.removePotionEffect(effect.getType());
                }
            }            
            if (player.getArrowsInBody() > 0) {
                player.setArrowsInBody(0);
            }

            KitManager.giveKit(player);
        });
        
        entityManager.clearLag();
        event.setDeathMessage(null);
        event.getDrops().clear();
        event.setDroppedExp(0);
        
        Random random = new Random();
        String selectedTitle = titles[random.nextInt(titles.length)];

        int attempts = 0;
        while (selectedTitle.equals(lastSentMessage) && attempts < 10) {
            selectedTitle = titles[random.nextInt(titles.length)];
            attempts++;
        }

        lastSentMessage = selectedTitle;
        
        player.sendTitle(
                Colorize.colorize("&6&l💀 DEATH"),
                Colorize.colorize(selectedTitle),
                10, 70, 20
            );
        
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize("&c💀 You died noob")));
        
        player.playSound(player.getLocation(), "custom.death", 1.0f, 1.0f);
    }
}
