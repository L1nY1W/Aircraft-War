package edu.hitsz.prop.Factory;

import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.FirePlusSupply;

public class FirePlusSupplyFactory implements PropFactory{
    @Override
    public AbstractProp createProp(int locationX, int locationY) {
        int speedX = 0;
        int speedY = 5;
        return new FirePlusSupply(locationX, locationY, speedX, speedY);
    }
}
