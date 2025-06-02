package game.behaviours.strategies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Map;

public class StandardBehaviourStrategy implements BehaviourStrategy{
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
