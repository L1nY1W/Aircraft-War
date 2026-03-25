package edu.hitsz.aircraft;

import edu.hitsz.aircraft.ShootStrategy.ScatterShootStrategy;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.Factory.PropFactory;
import edu.hitsz.prop.Factory.PropFactorySelector;

import java.util.LinkedList;
import java.util.List;

public class ElitePlusEnemy extends AbstractEnemy{
    public ElitePlusEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int shootCycle){
        super(locationX, locationY, speedX, speedY, hp, shootCycle);
        this.speedX = (Math.random() > 0.5) ? Math.abs(speedX) : -Math.abs(speedX);
        setShootStrategy(new ScatterShootStrategy(3, 10, 1));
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
    public void update() {
        hp = hp / 2;
        System.out.println("ElitePlusEnemy's HP：" + hp);
    }

    @Override
    public boolean canDropProp(){
        return true;
    }
    public double getPropDropRate(){
        return 0.6;
    };
    public int getScore(){
        return 50;
    }
    public int getMaxPropNum(){
        return 1;
    }
    @Override
    public List<AbstractProp> dropProp() {
        List<AbstractProp> props = new LinkedList<>();

        if (canDropProp() && Math.random() < getPropDropRate()) {
            PropFactory factory = PropFactorySelector.selectFactory();
            props.add(factory.createProp(getLocationX(), getLocationY()));
        }

        return props;
    }
}
