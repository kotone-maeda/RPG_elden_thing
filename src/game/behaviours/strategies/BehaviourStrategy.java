package game.behaviours.strategies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Map;

/**
 * An interface for defining a strategy to select an action
 * from a set of Behaviour objects for a given actor.
 *
 * @author Maeda Kotone
 */
public interface BehaviourStrategy {

    /**
     * Decides and returns an appropriate Action for the actor to perform,
     * based on the provided behaviours and the current game map.
     *
     * @param behaviours a map of priority-indexed behaviours
     * @param actor the actor whose turn it is
     * @param map the current game map
     * @return the chosen Action to be performed by the actor
     */
    Action decideAction(Map<Integer, Behaviour> behaviours, Actor actor, GameMap map);
}
