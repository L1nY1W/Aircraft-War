package edu.hitsz.aircraft.ShootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBananaBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.music.MusicManager;

import java.util.LinkedList;
import java.util.List;

public class StraightShootStrategy implements ShootStrategy{
    private final int shootNum;
    private final int power;
    private final int direction;

    public StraightShootStrategy(int shootNum, int power, int direction) {
        this.shootNum = shootNum;
        this.power = power;
        this.direction = direction;
    }

    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft){
        List<BaseBullet> res = new LinkedList<>();
            int x = aircraft.getLocationX();
            int y = aircraft.getLocationY() + direction * 2;
            int speedX = 0;
            int speedY = aircraft.getSpeedY() + direction * 5;
            BaseBullet bullet;
            for (int i = 0; i < shootNum; i++) {
                if (direction == -1) {
                    MusicManager.bulletMusic();
                    if (((HeroAircraft)aircraft).isBananaMode()){
                        bullet = new HeroBananaBullet(x + (i * 2 - shootNum + 1) * 10, y, speedX, speedY, power);
                    }else {
                        bullet = new HeroBullet(x + (i * 2 - shootNum + 1) * 10, y, speedX, speedY, power);
                    }
                }else {
                    bullet = new EnemyBullet(x + (i * 2 - shootNum + 1) * 10, y, speedX, speedY, power);
                }
                res.add(bullet);
            }
            return res;
    }
}
