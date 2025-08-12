package me.david.tiktok.handlers;

import java.util.Random;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import com.google.gson.JsonObject;
import me.david.tiktok.Main;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.TikTokManager;
import me.david.tiktok.utils.Colorize;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class ChatHandler implements TikTokManager {
	
	private Main instance = Main.getInstance();
	private EntityManager entityManager = instance.getEntityManager();
	
    private final Random random = new Random();

	private final String[] MESSAGES = {
	        "&b%s &awas lucky enough to spawn a zombie!",
	        "&aFortune favors &b%s! &aTheir message summoned a zombie!",
	        "&aThe Minecraft gods have chosen &b%s &ato unleash a zombie!",
	        "&aAgainst the odds, &b%s's &awords brought a zombie to life!",
	        "&b%s's &amessage was chosen… and a zombie has appeared!",
	        "&aDark forces heard &b%s &aand summoned a zombie!",
	        "&bb%s &awhispered into the void… and the void sent a zombie!",
	        "&aBeware! &b%s's &awords have awakened the undead!",
	        "&b%s &ajust triggered a zombie outbreak!",
	        "&aUh-oh! &b%s &aaccidentally opened a portal to the zombie realm!"
	};
	
	@Override
    public void handle(JsonObject json, Player player) {
        	
		String username = json.get("username").getAsString();
		String message = json.get("message").getAsString();
        
		String mobName = message.length() > 20 ? message.substring(0, 20) + "..." : message;
		
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize(String.format(MESSAGES[random.nextInt(MESSAGES.length)], username))));
        
        entityManager.spawnMob(Zombie.class, Colorize.colorize("&e"+mobName), 1, player, (Zombie z) -> {
    	    z.setCollidable(false);
    	    z.setAdult();
    	    z.setHealth(1);
    	});
    }
}
