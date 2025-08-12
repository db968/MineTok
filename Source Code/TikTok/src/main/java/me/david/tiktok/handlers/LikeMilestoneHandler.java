package me.david.tiktok.handlers;

import org.bukkit.entity.Player;
import com.google.gson.JsonObject;
import me.david.tiktok.Main;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.SoundsManager;
import me.david.tiktok.managers.TikTokManager;
import me.david.tiktok.sounds.CustomSound;
import me.david.tiktok.utils.Colorize;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class LikeMilestoneHandler implements TikTokManager {

	private Main instance = Main.getInstance();
	private EntityManager entityManager = instance.getEntityManager();
	private SoundsManager soundsManager = instance.getSoundsManager();
	
	@Override
    public void handle(JsonObject json, Player player) {
		
		int likes = json.get("likes").getAsInt();
		
		player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize("&aThank you all for likes!")));
		player.sendTitle(
			Colorize.colorize("&6&l👍 LIKES"),
            Colorize.colorize("&eWe reached &b"+likes+" &aLikes &6👍&7!"),
            10, 70, 20
		);

		entityManager.spawnTNTBomb(player, 20);
		soundsManager.playSound(player, CustomSound.TANKU_SO_MUCH);
    }
}
