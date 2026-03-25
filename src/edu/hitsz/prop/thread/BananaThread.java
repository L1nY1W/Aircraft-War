package edu.hitsz.prop.thread;

import edu.hitsz.aircraft.HeroAircraft;

public class BananaThread implements Runnable{
    private HeroAircraft hero;
    public BananaThread(HeroAircraft hero){
        this.hero = hero;
    }

    @Override
    public void run(){
        try {
            hero.setBananaMode(true);
            Thread.sleep(2000);
            hero.setBananaMode(false);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
