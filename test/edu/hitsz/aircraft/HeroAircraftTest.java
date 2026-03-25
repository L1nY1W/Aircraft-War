package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.HeroBullet;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HeroAircraftTest {
    private HeroAircraft heroAircraft;

    @BeforeEach
    void setHeroAircraft() throws Exception{
        Field instanceField = HeroAircraft.class.getDeclaredField("instance");
        instanceField.setAccessible(true);      // 允许访问private
        instanceField.set(null, null);      // 重置单例实例

        heroAircraft = HeroAircraft.getInstance();
    }

    @AfterEach
    void tearDown() throws Exception {
        Field instanceField = HeroAircraft.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
    }
    @Test
    void getInstance() {
        HeroAircraft instance1 = HeroAircraft.getInstance();
        HeroAircraft instance2 = HeroAircraft.getInstance();

        assertNotNull(instance1);
        assertSame(instance1, instance2);
    }

    @Test
    void forward() {
        int initialX = heroAircraft.getLocationX();
        int initialY = heroAircraft.getLocationY();

        heroAircraft.forward();

        assertEquals(initialX, heroAircraft.getLocationX());
        assertEquals(initialY, heroAircraft.getLocationY());
    }

    @Test
    void shoot() throws Exception{
        Field timeCountField = AbstractAircraft.class.getDeclaredField("cycleTime");
        timeCountField.setAccessible(true);
        timeCountField.set(heroAircraft, 600);
        List<BaseBullet> bullets = heroAircraft.shoot();

        assertEquals(1, bullets.size());

        BaseBullet bullet = bullets.get(0);

        assertEquals(heroAircraft.getLocationX(), bullet.getLocationX());
        assertTrue(bullet.getLocationY() < heroAircraft.getLocationY());

        assertEquals(-5, bullet.getSpeedY());
    }
}