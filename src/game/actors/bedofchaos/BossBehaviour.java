package game.actors.bedofchaos;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for BedOfChaos behaviors.
 *
 * BedOfChaos.playTurn() will iterate through a list of BossBehaviour instances.
 * Each behavior’s getAction(...) is called in order:
 *  - If it returns a non-null Action, playTurn() immediately returns that Action.
 *  - If it returns null, playTurn() proceeds to the next behavior.
 */
public interface BossBehaviour {

    /**
     * Returns an Action if this behavior wants to act this turn, or null otherwise.
     *
     * @param boss    the BedOfChaos instance
     * @param map     the current GameMap
     * @param display the Display for printing messages
     * @return an Action to execute, or null if this behavior does not act
     */
    Action getAction(BedOfChaos boss, GameMap map, Display display);
}
