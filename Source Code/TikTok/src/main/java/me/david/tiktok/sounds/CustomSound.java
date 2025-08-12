package me.david.tiktok.sounds;

public enum CustomSound {

	GIFT("custom.gift"),
    FOLLOW("custom.follow"),
    TANKU("custom.tanku"),
    TANKU_SO_MUCH("custom.tanku_so_much"),
    TANKU_TANKU_TANKU_TANKU("custom.tanku_tanku_tanku_tanku");
	
    private final String soundName;

    CustomSound(String soundName) {
        this.soundName = soundName;
    }

    public String getSoundName() {
        return soundName;
    }
}
