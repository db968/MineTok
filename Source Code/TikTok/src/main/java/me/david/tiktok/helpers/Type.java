package me.david.tiktok.helpers;

public enum Type {
	
    CHAT("chat"),
    GIFT("gift"),
    FOLLOW("follow"),
    SHARE("share"),
    LIKE("like"),
    LIKE_MILESTONE("like_milestone");

    private final String type;

    Type(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public static Type fromString(String type) {
        for (Type eventType : values()) {
            if (eventType.getType().equalsIgnoreCase(type)) {
                return eventType;
            }
        }
        return null;
    }
}
