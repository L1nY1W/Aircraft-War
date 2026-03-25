package edu.hitsz.aircraft.Factory;

import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.application.game.Game;

public class EliteEnemyFactory implements EnemyFactory{
    private Game game;

    @Override
    public AbstractEnemy createEnemy(){
        int locationX = (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_ENEMY_IMAGE.getWidth()));
        int locationY = (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05);

        double difficultyRate = game != null ? game.getDifficultyRate() : 1.0;

        int speedX = 1;
        int speedY = (int)(7 * difficultyRate);
        int hp = (int)(60 * difficultyRate);
        int shootCycle = (int)(800 / difficultyRate);
        return new EliteEnemy(locationX, locationY, speedX, speedY, hp, shootCycle);
    }
    public void setGame(Game game) {
        this.game = game;
    }
}
