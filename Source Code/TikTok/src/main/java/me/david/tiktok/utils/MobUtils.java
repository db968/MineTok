package me.david.tiktok.utils;

import java.util.Arrays;
import java.util.List;
import org.bukkit.entity.EntityType;

public class MobUtils {

	private static final List<EntityType> MOBS = Arrays.asList(
		EntityType.ZOMBIE,
		EntityType.SKELETON,
		EntityType.SPIDER,
		EntityType.CREEPER,
		EntityType.HOGLIN,
		EntityType.IRON_GOLEM,
		EntityType.WITHER,
		EntityType.WITHER_SKELETON,
		EntityType.RAVAGER,
		EntityType.WARDEN,
		EntityType.ENDER_DRAGON,
		EntityType.PHANTOM
	);

	public static boolean isValidMob(EntityType type) {
		return MOBS.contains(type);
	}
}
