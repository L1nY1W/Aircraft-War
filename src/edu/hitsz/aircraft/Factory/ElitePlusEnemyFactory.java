package edu.hitsz.aircraft.Factory;

import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.aircraft.ElitePlusEnemy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.application.game.Game;

public class ElitePlusEnemyFactory implements EnemyFactory{
    private Game game;

    @Override
    public AbstractEnemy createEnemy(){
        int locationX = (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_PLUS_ENEMY_IMAGE.getWidth()));
        int locationY = (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05);

        double difficultyRate = game != null ? game.getDifficultyRate() : 1.0;

        int speedX = (int) (1 * difficultyRate);
        int speedY = (int) (4 * difficultyRate);
        int hp = (int) (90 * difficultyRate);
        int shootCycle = (int) (1200 / difficultyRate);
        return new ElitePlusEnemy(locationX, locationY, speedX, speedY, hp, shootCycle);
    }
    public void setGame(Game game) {
        this.game = game;
    }
}
