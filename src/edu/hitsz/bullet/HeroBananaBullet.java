package edu.hitsz.bullet;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AbstractEnemy;

public class HeroBananaBullet extends HeroBullet{
    public HeroBananaBullet(int locationX, int locationY, int speedX, int speedY, int power) {
        super(locationX, locationY, speedX, speedY, power);
    }

    @Override
    public void update() {}

    public void onHit(AbstractAircraft enemy) {
        enemy.slipByBanana(); // 激活香蕉滑动状态
        this.vanish();
    }

}
