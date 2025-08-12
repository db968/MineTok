package me.david.tiktok.managers;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.david.tiktok.sounds.CustomSound;

public class SoundsManager {

	public void playSound(Player player, CustomSound customSound) {
        player.playSound(player.getLocation(), customSound.getSoundName(), 1.0f, 1.0f);
    }

    public void playSoundAtLocation(Location location, CustomSound customSound) {
        location.getWorld().playSound(location, customSound.getSoundName(), 1.0f, 1.0f);
    }	
}
