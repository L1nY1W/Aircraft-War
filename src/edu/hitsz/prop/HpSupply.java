package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;

public class HpSupply extends AbstractProp{

    private int healValue = 60;
    public HpSupply(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void activate(HeroAircraft heroAircraft){
        int currentHp = heroAircraft.getHp();
        int maxHp = heroAircraft.getMaxHp();
        int newHp = Math.min(currentHp + healValue , maxHp);
        heroAircraft.setHp(newHp);
        vanish();
    }
}
