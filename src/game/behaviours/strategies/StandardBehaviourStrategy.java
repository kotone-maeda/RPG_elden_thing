package game.behaviours.strategies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Map;

/**
 * A class representing a standard behaviour strategy.
 *
 * @author Maeda Kotone
 */
public class StandardBehaviourStrategy implements BehaviourStrategy{

    /**
     * Iterates through the behaviours in order, returning the first non-null Action.
     * If all behaviours return null, a DoNothingAction is returned.
     *
     * @param behaviours a map of priority-indexed behaviours
     * @param actor the actor making the decision
     * @param map the game map context
     * @return the chosen Action or a DoNothingAction if no action is available
     */
    @Override
    public Action decideAction(Map<Integer, Behaviour> behaviours, Actor actor, GameMap map) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(actor, map);
            if (action != null)
                return action;
        }
        return new DoNothingAction();
    }
}
