package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

public interface HatchCondition {
    boolean isValid(Location location, int turnsOnGround);
}
