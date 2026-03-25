package edu.hitsz.music;

public class MusicManager {
    private static boolean enabled = true;
    private static float bgmVolume = 1.0f;     // 背景音乐音量
    private static float effectVolume = 0.1f;  // 音效音量（统一为0.5）
    private static MusicThread bgm;
    private static MusicThread bgmBoss;

    private static final String BGM_FILE = "src/videos/bgm.wav";
    private static final String BGM_BOSS_FILE = "src/videos/bgm_boss.wav";
    private static final String BOMB_FILE = "src/videos/bomb_explosion.wav";
    private static final String BULLET_FILE = "src/videos/bullet.wav";
    private static final String BULLET_HIT_FILE = "src/videos/bullet_hit.wav";
    private static final String GAME_OVER_FILE = "src/videos/game_over.wav";
    private static final String SUPPLY_FILE = "src/videos/get_supply.wav";

    public static void setEnabled(boolean enabled) {
        MusicManager.enabled = enabled;
    }

    public static void playBackground() {
        if (!enabled) return;
        stopBossMusic();
        stopMusic();
        bgm = new MusicThread(BGM_FILE, true, bgmVolume);
        bgm.start();
    }

    public static void playBossBackground() {
        if (!enabled) return;
        stopBossMusic();
        stopMusic();
        bgmBoss = new MusicThread(BGM_BOSS_FILE, true, bgmVolume);
        bgmBoss.start();
    }

    public static void bombMusic() {
        if (!enabled) return;
        new MusicThread(BOMB_FILE, false, effectVolume).start();
    }

    public static void bulletHitMusic() {
        if (!enabled) return;
        new MusicThread(BULLET_HIT_FILE, false, effectVolume).start();
    }

    public static void bulletMusic() {
        if (!enabled) return;
        new MusicThread(BULLET_FILE, false, effectVolume).start();
    }

    public static void gameOverMusic() {
        if (!enabled) return;
        new MusicThread(GAME_OVER_FILE, false, bgmVolume).start();
    }

    public static void supplyMusic() {
        if (!enabled) return;
        new MusicThread(SUPPLY_FILE, false, effectVolume).start();
    }

    public static void stopMusic() {
        if (bgm != null) {
            bgm.stopMusic();
            bgm = null;
        }
    }

    public static void stopBossMusic() {
        if (bgmBoss != null) {
            bgmBoss.stopMusic();
            bgmBoss = null;
        }
    }

    public static void resumeBackground() {
        playBackground();
    }
}
