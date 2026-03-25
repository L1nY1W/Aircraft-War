package edu.hitsz.prop.Factory;

public class PropFactorySelector {
    public static PropFactory selectFactory() {
            switch ((int) (Math.random() * 7)) {
                case 0:
                    return new FireSupplyFactory();
                case 1:
                    return new BombSupplyFactory();
                case 2:
                    return new HpSupplyFactory();
                case 3:
                    return new FirePlusSupplyFactory();
                case 4:
                    return new ShieldSupplyFactory();
                case 5:
                    return new BananaSupplyFactory();
                default:
                    return new RandomSupplyFactory();
            }
    }
}
