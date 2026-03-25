package edu.hitsz.aircraft;

import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.BombObserver;

import java.util.List;

public abstract class AbstractEnemy extends AbstractAircraft implements BombObserver {

    public AbstractEnemy(int locationX, int locationY, int speedX, int speedY, int hp, int shootCycle){
        super(locationX, locationY, speedX, speedY, hp, shootCycle);
    }

    public abstract boolean canDropProp();
    public abstract int getScore();
    public abstract double getPropDropRate();
    public abstract int getMaxPropNum();
    public abstract List<AbstractProp> dropProp();

    @Override
    public void forward(){
        super.forward();
    }

    public void update(){}

}
