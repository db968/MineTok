package me.david.tiktok.managers;

import com.google.gson.JsonObject;
import org.bukkit.entity.Player;

public interface TikTokManager {
	
    void handle(JsonObject json, Player player);
}
