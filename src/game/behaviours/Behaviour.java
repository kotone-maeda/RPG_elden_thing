package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for actor behaviours.
 * Behaviours determine what actions an actor should take during their turn.
 */
public interface Behaviour {
    /**
     * Get the next action for this behaviour.
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return The action to perform, or null if no action should be performed
     */
    Action getAction(Actor actor, GameMap map);
} 