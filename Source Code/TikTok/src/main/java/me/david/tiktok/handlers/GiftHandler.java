package me.david.tiktok.handlers;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Hoglin;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.Player;
import org.bukkit.entity.Ravager;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Spider;
import org.bukkit.entity.Warden;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkeleton;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;

import com.google.gson.JsonObject;

import me.david.tiktok.Main;
import me.david.tiktok.helpers.Gift;
import me.david.tiktok.managers.DragonManager;
import me.david.tiktok.managers.EntityManager;
import me.david.tiktok.managers.SoundsManager;
import me.david.tiktok.managers.TikTokManager;
import me.david.tiktok.sounds.CustomSound;
import me.david.tiktok.utils.Colorize;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

public class GiftHandler implements TikTokManager {

	private Main instance = Main.getInstance();

    private final SoundsManager soundsManager = instance.getSoundsManager();
	private EntityManager entityManager = instance.getEntityManager();
	
	@Override
    public void handle(JsonObject json, Player player) {
        	
		String username = json.get("username").getAsString();
        String gift = json.get("gift").getAsString();
        int count = json.has("count") ? json.get("count").getAsInt() : 1;
        int coins = json.get("coins").getAsInt();
        
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize("&aThanks for the gift!")));

    	player.sendTitle(
            Colorize.colorize("&6&l🎁 GIFT"),
            Colorize.colorize("&b"+username+" &7sent &d"+gift+" &7x"+count+" [&6"+coins+" \uD83E\uDE99&7]"),
            10, 70, 20
        );
        
    	Location loc = player.getLocation().clone();
		loc.add(15, 0, 0);
		loc.setZ(3.516);
		entityManager.launchRewardFireworks(loc, 10);
		
        soundsManager.playSound(player, CustomSound.TANKU_TANKU_TANKU_TANKU);
    
        process(player, username, gift, coins, count);
    }
	
	private void process(Player player, String username, String gift, int coins, int count) {
	
		Gift giftEnum = Gift.getByName(gift);
	    
	    if (giftEnum == null) {
	        // Bukkit.broadcastMessage(Colorize.colorize("&cUnknown gift: " + gift));
	        return;
	    }
	    
	    switch (giftEnum) {
	    
	    	case ROSE:
	    		entityManager.spawnMob(Zombie.class, Colorize.colorize("&b"+username), (3 * count), player, (Zombie z) -> {
	        	    z.setAdult();
	        	    z.setCollidable(false);
	        	    z.setHealth(10.0);

	        	    ItemStack sword = new ItemStack(Material.IRON_SWORD);
	        	    z.getEquipment().setItemInMainHand(sword);
	        	    z.getEquipment().setItemInMainHandDropChance(0.0f);
	        	});
	    		break;
	    
	    	case GG:
	    		entityManager.spawnMob(Skeleton.class, Colorize.colorize("&b"+username), (5 * count), player, (Skeleton z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    	case FINGER_HEART:
	    		entityManager.spawnMob(Spider.class, Colorize.colorize("&b"+username), (10 * count), player, (Spider z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    	case ROSA:
	    		entityManager.spawnMob(Creeper.class, Colorize.colorize("&b"+username), (15 * count), player, (Creeper z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    	case FRIENDSHIP_NECKLACE:
	    		for (int i = 0; i < count; i++) {
	        		entityManager.spawnTNTBomb(player, 100);
	        	}
	    		break;
	    		
	    	case PERFUME:
	    		entityManager.spawnMob(Hoglin.class, Colorize.colorize("&b"+username), (5 * count), player, (Hoglin z) -> {
	        	    z.setCollidable(false);
	        	    z.setAdult();
	        	});
	    		break;
	    		
	    	case DOUGHNUT:
	    		entityManager.spawnMob(WitherSkeleton.class, Colorize.colorize("&b"+username), (20 * count), player, (WitherSkeleton z) -> {
	        	    z.setCollidable(false);
	        	});
	    	    break;
	    		
	    	case SIGN_LANGUAGE_LOVE:
	    		entityManager.spawnMob(IronGolem.class, Colorize.colorize("&b"+username), (5 * count), player, (IronGolem z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    		
	    	case BUTTERFLY:
	    		entityManager.spawnMob(Wither.class, Colorize.colorize("&b"+username), (5 * count), player, (Wither z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    	case HAND_HEART:
	    	case HAND_HEARTS:
	    		entityManager.spawnMob(Ravager.class, Colorize.colorize("&b"+username), (10 * count), player, (Ravager z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    	case CORGI:
	    		entityManager.spawnMob(Warden.class, Colorize.colorize("&b"+username), (20 * count), player, (Warden z) -> {
	        	    z.setCollidable(false);
	        	});
	    		break;
	    		
	    	case MONEY_GUN:
	    		DragonManager.spawnDragonAndPhantoms(player);
	    		break;
	    		
	    	case GALAXY:
	            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(Colorize.colorize("&aLIVE WILL BE TURNED OFF IMMEDIATELY!")));
	    		break;
	    		
	    	default:
	    		break;
	    }
	}
}