package edu.hitsz.prop.Factory;

import edu.hitsz.prop.AbstractProp;

public interface PropFactory {
    AbstractProp createProp(int locationX, int locationY);
}
