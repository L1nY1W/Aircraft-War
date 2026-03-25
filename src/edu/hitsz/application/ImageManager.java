package edu.hitsz.application;


import edu.hitsz.aircraft.*;
import edu.hitsz.bullet.*;
import edu.hitsz.prop.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 综合管理图片的加载，访问
 * 提供图片的静态访问方法
 *
 * @author hitsz
 */
public class ImageManager {

    /**
     * 类名-图片 映射，存储各基类的图片 <br>
     * 可使用 CLASSNAME_IMAGE_MAP.get( obj.getClass().getName() ) 获得 obj 所属基类对应的图片
     */
    private static final Map<String, BufferedImage> CLASSNAME_IMAGE_MAP = new HashMap<>();

    public static BufferedImage BACKGROUND_IMAGE_EASY;
    public static BufferedImage BACKGROUND_IMAGE_NORMAL;
    public static BufferedImage BACKGROUND_IMAGE_HARD;
    public static BufferedImage HERO_IMAGE;
    public static BufferedImage HERO_BULLET_IMAGE;
    public static BufferedImage ENEMY_BULLET_IMAGE;
    public static BufferedImage MOB_ENEMY_IMAGE;
    public static BufferedImage ELITE_ENEMY_IMAGE;
    public static BufferedImage FIRE_SUPPLY_IMAGE;
    public static BufferedImage BOMB_SUPPLY_IMAGE;
    public static BufferedImage HP_SUPPLY_IMAGE;
    public static BufferedImage ELITE_PLUS_ENEMY_IMAGE;
    public static BufferedImage BOSS_ENEMY_IMAGE;
    public static BufferedImage BULLET_PLUS_PROP_IMAGE;
    public static BufferedImage SHIELD_PROP_IMAGE;
    public static BufferedImage SHIELD_IMAGE;
    public static BufferedImage RANDOM_PROP_IMAGE;
    public static BufferedImage HERO_RING_BULLET_IMAGE;
    public static BufferedImage HERO_SCATTER_BULLET_IMAGE;
    public static BufferedImage BANANA_SUPPLY_IMAGE;
    public static BufferedImage BULLET_BANANA_IMAGE;

    static {
        try {

            BACKGROUND_IMAGE_EASY = ImageIO.read(new FileInputStream("src/images/bg.jpg"));
            BACKGROUND_IMAGE_NORMAL = ImageIO.read(new FileInputStream("src/images/bg2.jpg"));
            BACKGROUND_IMAGE_HARD = ImageIO.read(new FileInputStream("src/images/bg5.jpg"));

            HERO_IMAGE = ImageIO.read(new FileInputStream("src/images/hero.png"));
            MOB_ENEMY_IMAGE = ImageIO.read(new FileInputStream("src/images/mob.png"));
            ELITE_ENEMY_IMAGE = ImageIO.read(new FileInputStream("src/images/elite.png"));
            HERO_BULLET_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_hero.png"));
            ENEMY_BULLET_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_enemy.png"));
            FIRE_SUPPLY_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_bullet.png"));
            BOMB_SUPPLY_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_bomb.png"));
            HP_SUPPLY_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_blood.png"));
            ELITE_PLUS_ENEMY_IMAGE = ImageIO.read(new FileInputStream("src/images/elitePlus.png"));
            BOSS_ENEMY_IMAGE = ImageIO.read(new FileInputStream("src/images/boss.png"));
            BULLET_PLUS_PROP_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_bulletPlus.png"));
            SHIELD_PROP_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_shield.png"));
            SHIELD_IMAGE = ImageIO.read(new FileInputStream("src/images/shield.png"));
            RANDOM_PROP_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_random.png"));
            HERO_RING_BULLET_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_hero_ring.png"));
            HERO_SCATTER_BULLET_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_hero_scatter.png"));
            BANANA_SUPPLY_IMAGE = ImageIO.read(new FileInputStream("src/images/prop_banana.png"));
            BULLET_BANANA_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_banana.png"));


            CLASSNAME_IMAGE_MAP.put(HeroAircraft.class.getName(), HERO_IMAGE);
            CLASSNAME_IMAGE_MAP.put(MobEnemy.class.getName(), MOB_ENEMY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(EliteEnemy.class.getName(), ELITE_ENEMY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HeroBullet.class.getName(), HERO_BULLET_IMAGE);
            CLASSNAME_IMAGE_MAP.put(EnemyBullet.class.getName(), ENEMY_BULLET_IMAGE);
            CLASSNAME_IMAGE_MAP.put(FireSupply.class.getName(),FIRE_SUPPLY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(BombSupply.class.getName(),BOMB_SUPPLY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HpSupply.class.getName(), HP_SUPPLY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(ElitePlusEnemy.class.getName(), ELITE_PLUS_ENEMY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(BossEnemy.class.getName(), BOSS_ENEMY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(FirePlusSupply.class.getName(), BULLET_PLUS_PROP_IMAGE);
            CLASSNAME_IMAGE_MAP.put(ShieldSupply.class.getName(), SHIELD_PROP_IMAGE);
            CLASSNAME_IMAGE_MAP.put(RandomSupply.class.getName(), RANDOM_PROP_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HeroRingBullet.class.getName(), HERO_RING_BULLET_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HeroScatterBullet.class.getName(), HERO_SCATTER_BULLET_IMAGE);
            CLASSNAME_IMAGE_MAP.put(BananaSupply.class.getName(), BANANA_SUPPLY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HeroBananaBullet.class.getName(), BULLET_BANANA_IMAGE);

        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }
    }

    public static BufferedImage get(String className){
        return CLASSNAME_IMAGE_MAP.get(className);
    }

    public static BufferedImage get(Object obj){
        if (obj == null){
            return null;
        }
        return get(obj.getClass().getName());
    }

}
