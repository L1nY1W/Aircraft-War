package edu.hitsz.aircraft;

import edu.hitsz.aircraft.ShootStrategy.ShootStrategy;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.LinkedList;
import java.util.List;

/**
 * 所有种类飞机的抽象父类：
 * 敌机（BOSS, ELITE, MOB），英雄飞机
 *
 * @author hitsz
 */
public abstract class AbstractAircraft extends AbstractFlyingObject {
    /**
     * 生命值
     */
    protected int maxHp;
    protected int hp;
    protected int cycleTime;
    protected int shootCycle;    // 射击倒计时
    protected ShootStrategy shootStrategy;
    private boolean bananaSlipping = false;
    private int bananaSpeedX = 0;
    private int bananaSpeedY = 0;

    public AbstractAircraft(int locationX, int locationY, int speedX, int speedY, int hp, int shootCycle) {
        super(locationX, locationY, speedX, speedY);
        this.hp = hp;
        this.maxHp = hp;
        this.shootCycle = shootCycle;
        this.cycleTime = 0;
    }

    public void setShootStrategy(ShootStrategy shootStrategy){
        this.shootStrategy = shootStrategy;
    }

    public void decreaseHp(int decrease){
        hp -= decrease;
        if(hp <= 0){
            hp=0;
            vanish();
        }
    }

    public int getHp() {
        return hp;
    }
    public void setHp(int hp) {
        this.hp = Math.min(hp, maxHp);
    }
    public int getMaxHp() {return maxHp;}

    /**
     * 飞机射击方法，可射击对象必须实现
     * @return
     *  可射击对象需实现，返回子弹
     *  非可射击对象空实现，返回null
     */
    public List<BaseBullet> shoot(){
        if (shootStrategy != null && timeCountAndNewCycleJudgeHero()){
            return shootStrategy.shoot(this);
        }
        return new LinkedList<>();
    }

    public boolean timeCountAndNewCycleJudgeHero() {
        cycleTime += 40;
        if (cycleTime >= shootCycle) {
            // 跨越到新的周期
            cycleTime %= shootCycle;
            return true;
        } else {
            return false;
        }
    }

    public void setShootCycle(int shootCycle) {
        this.shootCycle = shootCycle;
    }

    public int getShootCycle() {
        return this.shootCycle;
    }

    public void slipByBanana() {
        if (this instanceof BossEnemy) return;
        bananaSlipping = true;
        bananaSpeedX = (int)((Math.random() - 0.5) * 20);
        bananaSpeedY = -10 - (int)(Math.random() * 5);
    }

    @Override
    public void forward(){
        if (bananaSlipping) {
            this.setLocationX(this.getLocationX() + bananaSpeedX);
            this.setLocationY(this.getLocationY() + bananaSpeedY);
            if (locationY < -50 || locationY > Main.WINDOW_HEIGHT + 50
                    || locationX < -50 || locationX > Main.WINDOW_WIDTH + 50) {
                vanish();
            }
        } else {
            super.forward();
        }
    }

    private void setLocationX(int locationX) {
        this.locationX = locationX;
    }

    private void setLocationY(int locationY) {
        this.locationY = locationY;
    }
}


