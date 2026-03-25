package edu.hitsz.aircraft.Factory;

import edu.hitsz.application.game.Game;

public class EnemyFactoryCreator {
    private static int bossCount = 0;

    public static EnemyFactory createFactory(Game game) {
        int score = game.getScore();
        String difficulty = game.getDifficulty();
        EnemyFactory factory;
        double elitePlusProb;
        double eliteProb;

        int bossScoreThreshold;
        switch (difficulty) {
            case "easy":
                bossScoreThreshold = 1000;
                break;
            case "normal":
                bossScoreThreshold = 800;
                break;
            default:
                bossScoreThreshold = 500;
        }

        switch (game.getDifficulty()) {
            case "easy":
                elitePlusProb = 0.02;
                eliteProb = 0.1;
                break;
            case "hard":
                elitePlusProb = 0.1;
                eliteProb = 0.5;
                break;
            default:
                elitePlusProb = 0.05;
                eliteProb = 0.25;
                break;
        }


        if (!"easy".equals(game.getDifficulty()) && score >= (bossCount + 1) * bossScoreThreshold) {
            if (Math.random() < 0.5) {
                bossCount++;
                BossEnemyFactory bossFactory = new BossEnemyFactory(bossCount);
                bossFactory.setGame(game);
                return bossFactory;
            }
        }
        if (Math.random() < elitePlusProb) {
            factory = new ElitePlusEnemyFactory();
        } else if (Math.random() <= elitePlusProb + eliteProb) {
            factory = new EliteEnemyFactory();
        }else{
            factory = new MobEnemyFactory();
        }
        factory.setGame(game);
        return factory;
    }


    public static void resetBossCount(){
        bossCount = 0;
    }
}
