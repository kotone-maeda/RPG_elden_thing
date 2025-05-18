package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface that defines a condition to be checked for an actor.
 * Conditions are used to determine if certain behaviors or actions should be performed.
 * 
 * @author Adrian B.
 */
public interface Condition {
    /**
     * Checks if the condition is valid for the given actor.
     * 
     * @param otherActor the actor to check the condition against
     * @return true if the condition is valid, false otherwise
     */
    boolean isValid(Actor otherActor);
}
