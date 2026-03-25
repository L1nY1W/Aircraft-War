package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;

public class RandomSupply extends AbstractProp{

    private AbstractProp actualProp;
    private boolean transformed = false;

    public RandomSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
        transToActualProp();
        setTransformed(true);
    }

    @Override
    public void activate(HeroAircraft heroAircraft){
        if (transformed && actualProp != null) {
            actualProp.activate(heroAircraft);
        }
        vanish();
    }

    public void transToActualProp(){
        int locationX = getLocationX();
        int locationY = getLocationY();
        int speedX = getSpeedX();
        int speedY = getSpeedY();
        switch ((int) (Math.random() * 3)){
            case 0:
                actualProp = new FireSupply(locationX, locationY, speedX, speedY);
                break;
            case 1:
                actualProp = new FirePlusSupply(locationX, locationY, speedX, speedY);
                break;
            case 2:
                actualProp = new HpSupply(locationX, locationY, speedX, speedY);
                break;
            default:
                actualProp = new ShieldSupply(locationX, locationY, speedX, speedY);
                break;
        }
        System.out.println("随机道具已转换为: " + actualProp.getClass().getSimpleName());
    }

    public void setTransformed(boolean transformed) {
        this.transformed = transformed;
    }
}
