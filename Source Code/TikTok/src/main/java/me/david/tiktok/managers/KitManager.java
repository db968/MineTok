package me.david.tiktok.managers;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

public class KitManager {

    public static void giveKit(Player player) {
        PlayerInventory inventory = player.getInventory();

        inventory.clear();
        
        ItemStack helmet = createEnchantedItem(Material.NETHERITE_HELMET, 
            new Enchantment[]{Enchantment.PROTECTION, Enchantment.THORNS}, new int[]{3, 2});
        ItemStack chestplate = createEnchantedItem(Material.NETHERITE_CHESTPLATE, 
            new Enchantment[]{Enchantment.PROTECTION, Enchantment.THORNS}, new int[]{3, 2});
        ItemStack leggings = createEnchantedItem(Material.NETHERITE_LEGGINGS, 
            new Enchantment[]{Enchantment.PROTECTION, Enchantment.THORNS}, new int[]{3, 2});
        ItemStack boots = createEnchantedItem(Material.NETHERITE_BOOTS, 
            new Enchantment[]{Enchantment.PROTECTION, Enchantment.THORNS, Enchantment.DEPTH_STRIDER}, new int[]{3, 2, 2});

        ItemStack sword = createEnchantedItem(Material.NETHERITE_SWORD, 
            new Enchantment[]{Enchantment.SHARPNESS, Enchantment.UNBREAKING}, 
            new int[]{3, 3});

        ItemStack gappleStack = new ItemStack(Material.GOLDEN_APPLE, 64);

        //ItemStack shield = new ItemStack(Material.SHIELD, 1);
        
        inventory.setHelmet(helmet);
        inventory.setChestplate(chestplate);
        inventory.setLeggings(leggings);
        inventory.setBoots(boots);

        inventory.setItem(0, sword);
        inventory.setItem(1, gappleStack);

        player.getInventory().setItemInOffHand(null);
    }


    
    private static ItemStack createEnchantedItem(Material material, Enchantment[] enchantments, int[] levels) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            for (int i = 0; i < enchantments.length; i++) {
                meta.addEnchant(enchantments[i], levels[i], true);
            }
            item.setItemMeta(meta);
        }
        return item;
    }
}
