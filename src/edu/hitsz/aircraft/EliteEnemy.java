package edu.hitsz.aircraft;

import edu.hitsz.aircraft.ShootStrategy.StraightShootStrategy;
import edu.hitsz.application.Main;
import edu.hitsz.application.game.Game;
import edu.hitsz.bullet.*;
import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.Factory.PropFactory;
import edu.hitsz.prop.Factory.PropFactorySelector;

import java.util.LinkedList;
import java.util.List;

public class EliteEnemy extends AbstractEnemy{


    public EliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int shootCycle){
        super(locationX, locationY, speedX, speedY, hp, shootCycle);
        this.speedX = (Math.random() > 0.5) ? Math.abs(speedX) : -Math.abs(speedX);
        setShootStrategy(new StraightShootStrategy(1, 10, 1));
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
        vanish();
    }

    @Override
    public boolean canDropProp(){
        return true;
    }
    public double getPropDropRate(){
        return 0.5;
    };
    public int getScore(){
        return 30;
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
