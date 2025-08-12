package me.david.tiktok.managers;

import org.bukkit.Bukkit;
import org.bukkit.Location;

public class LocationManager {

    public final Location getLocation() {
    	return new Location(Bukkit.getWorld("world"), 0.300, -60, 3.516, 270, 25);
	}
}
