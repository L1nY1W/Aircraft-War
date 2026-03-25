package edu.hitsz.aircraft.ShootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.bullet.HeroRingBullet;
import edu.hitsz.music.MusicManager;

import java.util.LinkedList;
import java.util.List;

import static java.lang.Math.PI;

public class RingShootStrategy implements ShootStrategy{
    private final int shootNum;
    private final int power;
    private final int direction;

    public RingShootStrategy(int shootNum, int power, int direction) {
        this.shootNum = shootNum;
        this.power = power;
        this.direction = direction;
    }

    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft){
        List<BaseBullet> res = new LinkedList<>();
            double centerX = aircraft.getLocationX();
            double centerY = aircraft.getLocationY();
            for (int i = 0; i < shootNum; i++) {
                double angle = 2 * PI * i / shootNum;
                double speedX = 5 * Math.cos(angle);
                double speedY = 5 * Math.sin(angle);

                double x = centerX + 25 * Math.cos(angle);
                double y = centerY + 25 * Math.sin(angle);

                BaseBullet bullet;
                if (direction == -1){
                    MusicManager.bulletMusic();
                    bullet = new HeroRingBullet((int) Math.round(x), (int) Math.round(y), (int) Math.round(speedX), (int) Math.round(speedY), power);
                }else {
                    bullet = new EnemyBullet((int) Math.round(x), (int) Math.round(y), (int) Math.round(speedX), (int) Math.round(speedY), power);
                }
                res.add(bullet);
            }
            return res;
    }
}
