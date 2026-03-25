package edu.hitsz.aircraft.Factory;

import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.aircraft.BossEnemy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.application.game.Game;

public class BossEnemyFactory implements EnemyFactory{
    private Game game;
    private int bossCount;

    public BossEnemyFactory(int bossCount){
        this.bossCount = bossCount;
    }
    @Override
    public AbstractEnemy createEnemy() {
        int locationX = (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.BOSS_ENEMY_IMAGE.getWidth()));
        int locationY = (int) (Main.WINDOW_HEIGHT * 0.3);

        double difficultyRate = game != null ? game.getDifficultyRate() : 1.0;
        String difficulty = game.getDifficulty();

        int speedX = (int) (1 * difficultyRate);
        int speedY = 0;
        int hp = difficulty == "hard" ? 300 * bossCount : 300;
        int shootCycle = (int) (1800 / difficultyRate);
        return new BossEnemy(locationX, locationY, speedX, speedY, hp, shootCycle);
    }

    public void setGame(Game game) {
        this.game = game;
    }


}
