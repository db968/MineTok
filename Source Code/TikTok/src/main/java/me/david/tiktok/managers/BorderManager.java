package me.david.tiktok.managers;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import me.david.tiktok.Main;

public class BorderManager {

    public static void createBorder(int startX, int endX) {
        Bukkit.getLogger().info("Starting to create the border from X: " + startX + " to X: " + endX);

        Bukkit.getScheduler().runTaskAsynchronously(Main.getInstance(), () -> {
            for (int x = startX; x <= endX; x++) {
                final int finalX = x;

                Bukkit.getLogger().info("[ASYNC] Queueing frame generation at X: " + finalX);

                Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> {
                    Bukkit.getLogger().info("[SYNC] Generating frame at X: " + finalX);
                    buildFrame(finalX, 0, -60);
                }, (x - startX) * 1L);
            }
        });
    }

    private static void buildFrame(int x, int z, int baseY) {
        World world = Bukkit.getWorld("world");
        if (world == null) {
            Bukkit.getLogger().warning("[ERROR] World 'world' not found!");
            return;
        }

        for (int y = baseY; y <= baseY + 4; y++) {
            world.getBlockAt(x, y, z).setType(Material.GLASS);
            world.getBlockAt(x, y, z + 6).setType(Material.GLASS);
        }

        for (int zTop = z; zTop <= z + 6; zTop++) {
            world.getBlockAt(x, baseY + 4, zTop).setType(Material.GLASS);
        }
    }
}
