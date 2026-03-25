package edu.hitsz.application.game;

import edu.hitsz.aircraft.*;
import edu.hitsz.application.HeroController;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.*;
import edu.hitsz.music.MusicManager;
import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.BananaSupply;
import edu.hitsz.prop.BombSupply;
import edu.hitsz.simpleTable;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import edu.hitsz.aircraft.Factory.*;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

/**
 * 游戏主面板，游戏启动
 *
 * @author hitsz
 */
public abstract class Game extends JPanel {

    protected String difficulty;
    protected double difficultyRate = 1.0;
    protected double eliteProbably = 0.25;
    /**
     * Scheduled 线程池，用于任务调度
     */
    private final ScheduledExecutorService executorService;

    /**
     * 时间间隔(ms)，控制刷新频率
     */
    private int timeInterval = 40;

    private final HeroAircraft heroAircraft;
    private final List<AbstractEnemy> enemyAircraft;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
    private final List<AbstractProp> props;

    /**
     * 屏幕中出现的敌机最大数量
     */
    protected int enemyMaxNumber = 5;

    /**
     * 当前得分
     */
    private int score = 0;
    /**
     * 当前时刻
     */
    private int time = 0;

    /**
     * 周期（ms)
     * 指示子弹的发射、敌机的产生频率
     */
    protected int difficultyCycle = 2000;

    private int heroCycleTime = 0;
    private int enemyCycleTime = 0;

    protected int enemyGenerateCycle = 600;

    /**
     * 游戏结束标志
     */
    private boolean gameOverFlag = false;

    public Game() {

        heroAircraft = HeroAircraft.getInstance();

        enemyAircraft = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        props = new LinkedList<>();

        MusicManager.playBackground();

        /**
         * Scheduled 线程池，用于定时任务调度
         * 关于alibaba code guide：可命名的 ThreadFactory 一般需要第三方包
         * apache 第三方库： org.apache.commons.lang3.concurrent.BasicThreadFactory
         */
        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        //启动英雄机鼠标监听
        new HeroController(this, heroAircraft);
    }

    public abstract void initDifficulty();

    public abstract void increaseDifficulty();

    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public final void action() {
        initDifficulty();

        // 定时任务：绘制、对象产生、碰撞判定、击毁及结束判定
        Runnable task = () -> {

            time += timeInterval;


            // 周期性执行（控制频率）
            if (timeCountAndNewCycleJudgeHero()) {
                System.out.println(time);
                increaseDifficulty();
            }

            gameStep();

        };

        /**
         * 以固定延迟时间进行执行
         * 本次任务执行完成后，需要延迟设定的延迟时间，才会执行新的任务
         */
        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);

    }

    //***********************
    //      Action 各部分
    //***********************
    private void createEnemy() {
        EnemyFactory factory = EnemyFactoryCreator.createFactory(this);
        AbstractEnemy enemy = factory.createEnemy();
        enemyAircraft.add(enemy);
    }

    public int getScore(){
        return score;
    }
    public String getDifficulty(){
        return difficulty;
    }
    public double getDifficultyRate(){
        return difficultyRate;
    }

    private boolean timeCountAndNewCycleJudgeHero() {
        heroCycleTime += timeInterval;
        if (heroCycleTime >= difficultyCycle) {
            // 跨越到新的周期
            heroCycleTime %= difficultyCycle;
            return true;
        } else {
            return false;
        }
    }

    private boolean timeCountAndNewCycleJudgeEnemy() {
        enemyCycleTime += timeInterval;
        if (enemyCycleTime >= enemyGenerateCycle) {
            // 跨越到新的周期
            enemyCycleTime %= enemyGenerateCycle;
            return true;
        } else {
            return false;
        }
    }

    private void shootAction() {
        // TODO 敌机射击
        for (AbstractEnemy enemy : enemyAircraft) {
                List<BaseBullet> bullets = enemy.shoot();
                if (!bullets.isEmpty()) {
                    enemyBullets.addAll(bullets);
                }
        }
        // 英雄射击
            heroBullets.addAll(heroAircraft.shoot());

    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircraft) {
            enemyAircraft.forward();
        }
    }

    private void propsMoveAction() {
        for (AbstractProp prop :props){
            prop.forward();
        }
    }

    private void gameOver(){
        MusicManager.stopMusic();
        MusicManager.stopBossMusic();
        MusicManager.gameOverMusic();
        executorService.shutdown();
        gameOverFlag = true;
        SwingUtilities.invokeLater(() -> {
            simpleTable table = new simpleTable(score, difficulty);
            table.nameInput();
            Main.cardPanel.add(table.MainPanel, "scoreTable");
            Main.cardLayout.show(Main.cardPanel, "scoreTable");
        });
        System.out.println("Game Over!");
        reset();
    }

    private void gameStep(){
        if (timeCountAndNewCycleJudgeEnemy()){
            // 新敌机产生
            if (enemyAircraft.size() < enemyMaxNumber) {
                createEnemy();
            }
        }
        // 飞机射出子弹
        shootAction();

        // 子弹移动
        bulletsMoveAction();

        // 飞机移动
        aircraftsMoveAction();

        propsMoveAction();

        // 撞击检测
        crashCheckAction();

        // 后处理
        postProcessAction();

        //每个时刻重绘界面
        repaint();

        // 游戏结束检查英雄机是否存活
        if (heroAircraft.getHp() <= 0) {
            // 游戏结束
            gameOver();
        }
    }

    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    private void crashCheckAction() {
        // TODO 敌机子弹攻击英雄
        for (BaseBullet bullet : enemyBullets) {
            if(bullet.notValid() || heroAircraft.notValid()) {
                continue;
            }
            if (bullet.crash(heroAircraft)) {
                if (heroAircraft.isShield()){
                    bullet.vanish();
                }else{
                    heroAircraft.decreaseHp(bullet.getPower());
                    bullet.vanish();
                }
            }
        }
        // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircraft) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    MusicManager.bulletHitMusic();
                    if (bullet instanceof HeroBananaBullet){
                        ((HeroBananaBullet) bullet).onHit(enemyAircraft);
                        bullet.vanish();
                    }else{
                        enemyAircraft.decreaseHp(bullet.getPower());
                        bullet.vanish();
                    }
                    if (enemyAircraft.notValid()) {
                        // TODO 获得分数，产生道具补给
                        if (enemyAircraft instanceof AbstractEnemy) {
                            AbstractEnemy enemy = (AbstractEnemy) enemyAircraft;
                            score += enemy.getScore();
                            List<AbstractProp> droppedProps = enemy.dropProp();
                            for (AbstractProp prop : droppedProps) {
                                if (prop != null) {
                                    props.add(prop);
                                }
                            }
                        }
                    }
                }
                // 英雄机 与 敌机 相撞，均损毁
                if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                    enemyAircraft.vanish();
                    heroAircraft.decreaseHp(Integer.MAX_VALUE);
                }
            }
        }

        // Todo: 我方获得道具，道具生效
        for (AbstractProp prop : props){
            if (prop.notValid()){
                continue;
            }
            if (prop.crash(heroAircraft)){
                MusicManager.supplyMusic();
                if (prop instanceof BombSupply){
                    BombSupply bomb = (BombSupply) prop;
                    bomb.addAllObservers(enemyAircraft);
                    bomb.addAllObservers(enemyBullets);
                    score += bombScore();
                }
                prop.activate(heroAircraft);
            }
        }
    }

    public int bombScore(){
        int totScore = 0;
        for (AbstractEnemy enemy : enemyAircraft){
            if (enemy instanceof MobEnemy || enemy instanceof EliteEnemy) {
                totScore += enemy.getScore();
            }
        }
        System.out.println("MobEnemy & EliteEnemy Score:" + totScore);
        return totScore;
    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * <p>
     * 无效的原因可能是撞击或者飞出边界
     */
    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircraft.removeIf(AbstractFlyingObject::notValid);
        props.removeIf(AbstractFlyingObject::notValid);
    }

    protected void reset() {
        HeroAircraft.resetInstance();
        HeroAircraft hero = HeroAircraft.getInstance();
        EnemyFactoryCreator.resetBossCount();

        this.time = 0;
        this.gameOverFlag = false;

        enemyAircraft.clear();
        heroBullets.clear();
        enemyBullets.clear();
        props.clear();

        new HeroController(this, hero);

    }


    //***********************
    //      Paint 各部分
    //***********************

    /**
     * 重写paint方法
     * 通过重复调用paint方法，实现游戏动画
     *
     * @param
     */

    public abstract void backgroundPaint(Graphics g);

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        backgroundPaint(g);

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);

        paintImageWithPositionRevised(g, enemyAircraft);
        paintImageWithPositionRevised(g,props);

        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        if (heroAircraft.isShield()){
            g.drawImage(ImageManager.SHIELD_IMAGE, heroAircraft.getLocationX() - ImageManager.SHIELD_IMAGE.getWidth() / 2,
                    heroAircraft.getLocationY() - ImageManager.SHIELD_IMAGE.getHeight() - 10, null);
        }

        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }


}
