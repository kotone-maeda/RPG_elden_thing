package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for objects that can be broken.
 * Implementing this interface indicates that an object can be targeted by break actions.
 */
public interface Breakable {
    /**
     * Called when this object is broken
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    String onBroken(Actor breaker, GameMap map);
}