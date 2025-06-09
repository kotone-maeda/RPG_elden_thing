package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface that defines the ability for an actor to say monologues.
 * Actors implementing this interface can provide context-specific dialogue
 * based on the actor they're speaking to and their current location.
 * 
 * @author Adrian B.
 */
public interface Listenable {
    /**
     * Generates a monologue for the given actor at the specified location.
     * The monologue can be customized based on the actor's characteristics
     * and the current location.
     * 
     * @param actor the actor who will receive the monologue
     * @param location the current location where the monologue is being said
     * @return a String containing the monologue to be spoken
     */
    String sayMonologue(Actor actor, Location location);
}
