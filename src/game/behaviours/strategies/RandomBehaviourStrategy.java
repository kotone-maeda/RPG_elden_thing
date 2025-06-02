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

public class RandomBehaviourStrategy implements BehaviourStrategy{
    private final Random rand = new Random();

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
