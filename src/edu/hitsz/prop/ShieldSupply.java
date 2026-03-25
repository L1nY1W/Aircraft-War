package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.prop.thread.ShieldThread;

public class ShieldSupply extends AbstractProp{
    public ShieldSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }
    @Override
    public void activate(HeroAircraft heroAircraft){
        System.out.println("绘制护盾道具：" + locationX + "," + locationY);
        System.out.println("ShieldSupply apply!");
        vanish();
        new Thread(new ShieldThread(heroAircraft)).start();
    }
}
