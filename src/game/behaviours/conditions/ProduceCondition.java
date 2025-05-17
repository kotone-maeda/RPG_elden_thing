package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents a condition that determines whether an actor is allowed to produce something.
 *
 * @author Maeda Kotone
 */
public interface ProduceCondition {
    /**
     * Checks whether the producer is allowed to produce something under the current conditions.
     *
     * @param producer the actor that is attempting to produce something
     * @param map      the current game map where the actor is located
     * @return true if the production is allowed; false otherwise
     */
    boolean isValid(Actor producer, GameMap map);
}
