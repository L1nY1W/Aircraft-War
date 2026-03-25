package edu.hitsz.prop.thread;

import edu.hitsz.aircraft.HeroAircraft;

public class ShieldThread implements Runnable{
    private HeroAircraft hero;

    public ShieldThread(HeroAircraft hero){
        this.hero = hero;
    }

    @Override
    public void run(){
        try {
            hero.setShield(true);
            Thread.sleep(5000);
            hero.setShield(false);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
