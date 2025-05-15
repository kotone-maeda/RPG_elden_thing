package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ProduceAction;
import game.actions.Producible;

/**
 *
 */
public class ProduceBehaviour implements Behaviour {
    Producible producer;

    public ProduceBehaviour(Producible producer)
    {
        this.producer = producer;
    }

    /**
     * Returns a MoveAction to wander to a random location, if possible.
     * If no movement is possible, returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map that actor is currently on
     * @return an ProduceAction, or null if producer cannot produce.
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if(!producer.canProduce(map))
        {
            return null;
        }
        return new ProduceAction(producer);
    }
}
