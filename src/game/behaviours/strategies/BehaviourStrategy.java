package game.behaviours.strategies;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Map;

public interface BehaviourStrategy {
    Action decideAction(Map<Integer, Behaviour> behaviours, Actor actor, GameMap map);
}
