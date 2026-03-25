package edu.hitsz.application.game;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

import java.awt.*;

public class EasyGame extends Game{

    private int backGroundTop = 0;

    public EasyGame() {
        super();
        this.difficulty = "easy";
        this.enemyMaxNumber = 3;
    }

    @Override
    public void backgroundPaint(Graphics g){
        g.drawImage(ImageManager.BACKGROUND_IMAGE_EASY, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE_EASY, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }
    }

    @Override
    public void initDifficulty() {
        this.difficultyRate = 1.0;
        this.enemyGenerateCycle = 700;
    }

    public void increaseDifficulty(){};

}
