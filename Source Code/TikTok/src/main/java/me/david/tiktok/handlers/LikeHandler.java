package me.david.tiktok.handlers;

import org.bukkit.entity.Player;
import com.google.gson.JsonObject;
import me.david.tiktok.managers.TikTokManager;
import me.david.tiktok.utils.Colorize;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class LikeHandler implements TikTokManager {
	
	@Override
    public void handle(JsonObject json, Player player) {
		
        String username = json.get("username").getAsString();

        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize("&6&l👍 &b"+username+" &aliked the LIVE!")));
	}
}