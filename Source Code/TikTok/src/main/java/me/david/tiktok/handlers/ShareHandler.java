package me.david.tiktok.handlers;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;
import com.google.gson.JsonObject;
import me.david.tiktok.Main;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.SoundsManager;
import me.david.tiktok.managers.TikTokManager;
import me.david.tiktok.sounds.CustomSound;
import me.david.tiktok.utils.Colorize;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class ShareHandler implements TikTokManager {

	private Main instance = Main.getInstance();
	private SoundsManager soundsManager = instance.getSoundsManager();
	private EntityManager entityManager = instance.getEntityManager();
	
	@Override
	public void handle(JsonObject json, Player player) {
		
        String username = json.get("username").getAsString();
		
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize("&aThanks for the share!")));
        player.sendTitle(
            Colorize.colorize("&6&l🔗 SHARE"),
            Colorize.colorize("&b"+username+" &ashared the live&7!"),
            10, 70, 20
        );
        
        soundsManager.playSound(player, CustomSound.TANKU);
        
    	entityManager.spawnMob(Zombie.class, Colorize.colorize("&c"+username), 3, player, (Zombie z) -> {
    	    z.setAdult();
    	    z.setCollidable(false);

    	    ItemStack sword = new ItemStack(Material.IRON_SWORD);
    	    z.getEquipment().setItemInMainHand(sword);
    	    z.getEquipment().setItemInMainHandDropChance(0.0f);
    	});
	}
}