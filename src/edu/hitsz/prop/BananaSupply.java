package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.prop.thread.BananaThread;

public class BananaSupply extends AbstractProp{
    public BananaSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void activate(HeroAircraft heroAircraft) {
        vanish();
        new Thread(new BananaThread(heroAircraft)).start();
    }
}
