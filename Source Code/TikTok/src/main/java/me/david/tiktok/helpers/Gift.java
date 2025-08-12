package me.david.tiktok.helpers;

public enum Gift {
	
    ROSE("Rose", 1),
    GG("GG", 1),
    FINGER_HEART("Finger Heart", 5),
    ROSA("Rosa", 10),
    FRIENDSHIP_NECKLACE("Friendship Necklace", 10),
    PERFUME("Perfume", 20),
    DOUGHNUT("Doughnut", 30),
    SIGN_LANGUAGE_LOVE("Sign language love", 49),
    BUTTERFLY("Butterfly", 88),
    HAND_HEART("Hand Heart", 100),
    HAND_HEARTS("Hand Hearts", 100),
    CORGI("Corgi", 299),
    FOREVER_ROSA("Forever Rosa", 399),
    MONEY_GUN("Money Gun", 500),
    SWAN("Swan", 699),
    TRAIN("Train", 899),
    GALAXY("Galaxy", 1000);

    private final String name;
    private final int coins;

    Gift(String name, int coins) {
        this.name = name;
        this.coins = coins;
    }

    public String getName() {
        return name;
    }

    public int getCoins() {
        return coins;
    }

    public static Gift getByName(String giftName) {
        for (Gift gift : values()) {
            if (gift.getName().equalsIgnoreCase(giftName)) {
                return gift;
            }
        }
        return null;
    }
}