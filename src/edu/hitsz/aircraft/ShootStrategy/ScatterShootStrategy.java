package edu.hitsz.aircraft.ShootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.bullet.HeroScatterBullet;
import edu.hitsz.music.MusicManager;

import java.util.LinkedList;
import java.util.List;

public class ScatterShootStrategy implements ShootStrategy{
    private final int shootNum;
    private final int power;
    private final int direction;

    public ScatterShootStrategy(int shootNum, int power, int direction) {
        this.shootNum = shootNum;
        this.power = power;
        this.direction = direction;
    }

    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft){
        List<BaseBullet> res = new LinkedList<>();
            int x = aircraft.getLocationX();
            int y = aircraft.getLocationY() + 20;

            int speedY = aircraft.getSpeedY() + direction * 8;

        for (int i = 0; i < shootNum; i++) {
            int speedX = (i - shootNum / 2) * 2; // 横向分散速度

            BaseBullet bullet;
            if (direction == -1) {
                MusicManager.bulletMusic();
                bullet = new HeroScatterBullet(x, y, speedX, speedY, power);
            } else {
                bullet = new EnemyBullet(x, y, speedX, speedY, power);
            }
            res.add(bullet);
        }
        return res;
    }
}
