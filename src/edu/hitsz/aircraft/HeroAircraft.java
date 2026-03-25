package edu.hitsz.aircraft;

import edu.hitsz.aircraft.ShootStrategy.RingShootStrategy;
import edu.hitsz.aircraft.ShootStrategy.ScatterShootStrategy;
import edu.hitsz.aircraft.ShootStrategy.StraightShootStrategy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

/**
 * 英雄飞机，游戏玩家操控
 * @author hitsz
 */
public class HeroAircraft extends AbstractAircraft {

    private volatile static HeroAircraft instance = null;

    private int initHp;

    private int initShootCycle = 500;

    private boolean isSetShield = false;

    private boolean isBananaMode = false;

    /**
     * @param locationX 英雄机位置x坐标
     * @param locationY 英雄机位置y坐标
     * @param speedX 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param speedY 英雄机射出的子弹的基准速度（英雄机无特定速度）
     * @param hp    初始生命值
     */
    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp, int shootCycle) {
        super(locationX, locationY, speedX, speedY, hp,shootCycle);
        setShootStrategy(new StraightShootStrategy(1, 30, -1));
        this.initHp = hp;
        this.initShootCycle = shootCycle;
    }

    public static HeroAircraft getInstance(){
        if (instance == null) {
            synchronized (HeroAircraft.class) {
                if (instance == null) {
                    instance = new HeroAircraft(Main.WINDOW_WIDTH / 2,
                            Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight() ,
                            0, 0, 100, 500);
                }
            }
        }
        return instance;
    }

    public void switchToScatter(){
        setShootStrategy(new ScatterShootStrategy(5, 20, -1));
    }

    public void switchToRing(){
        setShootStrategy(new RingShootStrategy(20, 20, -1));
    }

    public void switchToStraight(){
        setShootStrategy(new StraightShootStrategy(1, 30, -1));
    }

    @Override
    public void forward() {
        // 英雄机由鼠标控制，不通过forward函数移动
    }

    public static void resetInstance() {
        instance = null;
    }

    public void setShield(boolean isSetShield){
        this.isSetShield = isSetShield;
    }

    public boolean isShield(){
        return isSetShield;
    }

    public boolean isBananaMode() {
        return isBananaMode;
    }

    public void setBananaMode(boolean bananaMode) {
        isBananaMode = bananaMode;
    }
}
