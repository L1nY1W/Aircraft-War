package edu.hitsz.prop.thread;

import edu.hitsz.aircraft.HeroAircraft;

import java.util.Objects;

public class FireThread implements Runnable{
    private HeroAircraft hero;
    private String type;
    public FireThread(HeroAircraft hero, String type){
        this.hero = hero;
        this.type = type;
    }

    @Override
    public void run(){
        try {
            if (Objects.equals(type, "scatter")) {
                hero.switchToScatter();
            } else if (Objects.equals(type, "ring")) {
                hero.switchToRing();
            }
            Thread.sleep(5000);
            hero.switchToStraight();
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
