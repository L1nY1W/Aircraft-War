package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.prop.thread.FireThread;

public class FireSupply extends AbstractProp{

    public FireSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void activate(HeroAircraft heroAircraft) {
        heroAircraft.switchToScatter();
        vanish();
        new Thread(new FireThread(heroAircraft, "scatter")).start();
    }
}
