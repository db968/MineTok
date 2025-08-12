package me.david.tiktok.handlers;

import java.util.EnumMap;
import java.util.Map;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import me.david.tiktok.Main;
import me.david.tiktok.helpers.Type;
import me.david.tiktok.managers.TikTokManager;

public class TikTokHandler {

    private final Main instance = Main.getInstance();
    private final Map<Type, TikTokManager> managers = new EnumMap<>(Type.class);
    private final Gson gson = new Gson();

    public TikTokHandler() {
        managers.put(Type.GIFT, new GiftHandler());
        managers.put(Type.FOLLOW, new FollowHandler());
        managers.put(Type.SHARE, new ShareHandler());
        managers.put(Type.LIKE, new LikeHandler());
        managers.put(Type.LIKE_MILESTONE, new LikeMilestoneHandler());
        managers.put(Type.CHAT, new ChatHandler());
    }

    public void processMessage(String message) {
        try {
            JsonObject json = gson.fromJson(message, JsonObject.class);

            if (!json.has("type")) {
                // Bukkit.broadcastMessage(Colorize.colorize("&c[TikTok] ⚠️ Received JSON without 'type': " + message));
                return;
            }

            Type eventType = Type.fromString(json.get("type").getAsString());
            if (eventType == null) {
                // Bukkit.broadcastMessage(Colorize.colorize("&c[TikTok] ❌ Unknown event type: " + json.get("type").getAsString()));
                return;
            }

            Player player = Bukkit.getOnlinePlayers().stream().findFirst().orElse(null);
            if (player == null) {
                // Bukkit.broadcastMessage(Colorize.colorize("&c[TikTok] ⚠️ No online players to process event: " + eventType));
                return;
            }

            Bukkit.getScheduler().runTask(instance, () -> {
                TikTokManager manager = managers.get(eventType);
                if (manager != null) {
                    manager.handle(json, player);
                    // Bukkit.broadcastMessage(Colorize.colorize(eventType.name() + " &ahandled successfully"));
                } /* else {
                    Bukkit.broadcastMessage(Colorize.colorize("&c[TikTok] ❌ No handler found for event: " + eventType));
                } */
            });

        } catch (Exception e) {
            // Bukkit.broadcastMessage(Colorize.colorize("&c[TikTok] ❌ Error processing message: " + e.getMessage() + " | Raw JSON: " + message));
        }
    }
}
