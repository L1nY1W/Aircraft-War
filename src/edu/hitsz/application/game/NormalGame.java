package edu.hitsz.application.game;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

import java.awt.*;

public class NormalGame extends Game{
    private int backGroundTop = 0;
    public HeroAircraft hero = HeroAircraft.getInstance();

    public NormalGame(){
        super();
        this.difficulty = "normal";
        this.enemyMaxNumber = 5;
        hero.setShootCycle(450);
    }
    @Override
    public void backgroundPaint(Graphics g){
        g.drawImage(ImageManager.BACKGROUND_IMAGE_NORMAL, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE_NORMAL, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }
    }

    @Override
    public void initDifficulty() {
        this.difficultyRate = 1.1;
        this.enemyGenerateCycle = 500;
    }

    public void increaseDifficulty(){
        if (difficultyRate <= 2.0){
            this.difficultyRate += 0.01;
        }
        if (enemyGenerateCycle >= 200){
            enemyGenerateCycle -= 5;
        }
        System.out.println("[难度提升]  diffcultyRate = " + String.format("%.2f", difficultyRate) + "  enemyGernateCycle = " + enemyGenerateCycle);
    };

}
