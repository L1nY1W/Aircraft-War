package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.prop.thread.FireThread;

public class FirePlusSupply extends AbstractProp{
    public FirePlusSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void activate(HeroAircraft heroAircraft) {
        heroAircraft.switchToRing();
        vanish();
        new Thread(new FireThread(heroAircraft, "ring")).start();
    }
}
