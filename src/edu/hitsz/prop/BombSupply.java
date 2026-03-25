package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.music.MusicManager;

import java.util.ArrayList;
import java.util.List;

public class BombSupply extends AbstractProp{

    private List<BombObserver> observerList = new ArrayList<>();

    public BombSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    public void addAllObservers(List<? extends BombObserver> observers){
        observerList.addAll(observers);
    }

    public void notifyObservers(){
        for (BombObserver observer: observerList){
            observer.update();
        }
    }

    @Override
    public void activate(HeroAircraft heroAircraft){
        MusicManager.bombMusic();
        notifyObservers();
        vanish();
    }
}
