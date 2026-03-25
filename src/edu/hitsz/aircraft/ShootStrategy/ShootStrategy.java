package edu.hitsz.aircraft.ShootStrategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.bullet.BaseBullet;

import java.util.List;

public interface ShootStrategy {

    List<BaseBullet> shoot(AbstractAircraft aircraft);
}
