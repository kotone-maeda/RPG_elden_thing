package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface for curable class.
 *
 * @author Maeda Kotone
 */
public interface Curable {
    /**
     * Function to cure the curable object.
     * @param actor The actor who cures the curable object.
     * @param currentLocation   The location of the curable object.
     */
    void cure(Actor actor, Location currentLocation);
}
