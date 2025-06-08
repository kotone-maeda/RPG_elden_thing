package game.behaviours.strategies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * A class representing a standard behaviour strategy.
 *
 * @author Maeda Kotone
 */
public class RandomBehaviourStrategy implements BehaviourStrategy{
    private final Random rand = new Random();

    /**
     * Randomly selects a Behaviour from the provided map and executes its Action.
     * If the behaviour returns null, or if the behaviour list is empty, returns a DoNothingAction.
     *
     * @param behaviours a map of priority-indexed behaviours
     * @param actor the actor making the decision
     * @param map the game map context
     * @return the selected Action, or a DoNothingAction if no valid action is found
     */
    @Override
    public Action decideAction(Map<Integer, Behaviour> behaviours, Actor actor, GameMap map) {
        List<Behaviour> behaviourList = new ArrayList<>(behaviours.values());
        if(!behaviourList.isEmpty()){
            Behaviour selected = behaviourList.get(rand.nextInt(behaviourList.size()));
            Action action = selected.getAction(actor, map);
            if (action != null)
                return action;
        }
        return new DoNothingAction();
    }
}
