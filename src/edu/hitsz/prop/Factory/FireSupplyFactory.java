package edu.hitsz.prop.Factory;

import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.FireSupply;

public class FireSupplyFactory implements PropFactory{
    @Override
    public AbstractProp createProp(int locationX, int locationY) {
        int speedX = 0;
        int speedY = 5;
        return new FireSupply(locationX, locationY, speedX, speedY);
    }
}
