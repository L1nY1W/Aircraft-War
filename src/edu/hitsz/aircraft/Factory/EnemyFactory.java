package edu.hitsz.aircraft.Factory;

import edu.hitsz.aircraft.AbstractEnemy;
import edu.hitsz.application.game.Game;

public interface EnemyFactory {
    AbstractEnemy createEnemy();
    void setGame(Game game);
}
