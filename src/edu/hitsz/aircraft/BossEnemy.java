package edu.hitsz.aircraft;

import edu.hitsz.aircraft.ShootStrategy.RingShootStrategy;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.music.MusicManager;
import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.Factory.PropFactory;
import edu.hitsz.prop.Factory.PropFactorySelector;

import java.util.LinkedList;
import java.util.List;

import static java.lang.Math.PI;

public class BossEnemy extends AbstractEnemy{

    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int shootCycle){
        super(locationX, locationY, speedX, speedY, hp, shootCycle);
        this.speedX = (Math.random() > 0.5) ? Math.abs(speedX) : -Math.abs(speedX);
        setShootStrategy(new RingShootStrategy(20, 20, 1));
        MusicManager.playBossBackground();
    }
    @Override
    public void forward(){
        super.forward();
        if (Math.random() < 0.01) {
            speedX = -speedX;
        }
        if(locationY > Main.WINDOW_HEIGHT){
            vanish();
        }
    }
    @Override
    public void vanish() {
        super.vanish();
        MusicManager.stopBossMusic();
        MusicManager.resumeBackground();
    }

    @Override
    public boolean canDropProp(){
        return true;
    }
    public double getPropDropRate(){
        return 0.8;
    };
    public int getScore(){
        return 100;
    }
    public int getMaxPropNum(){
        return 3;
    }

    @Override
    public List<AbstractProp> dropProp() {
        int maxDrop = getMaxPropNum();
        double rate = getPropDropRate();
        List<AbstractProp> props = new LinkedList<>();

        int i;
        for (i = 0; i < maxDrop; i++) {
            if (Math.random() < rate) {
                PropFactory factory = PropFactorySelector.selectFactory();
                props.add(factory.createProp(getLocationX() + (i - 1) * 30, getLocationY()));
            }
        }
        return props;
    }
}
