package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ProduceAction;
import game.actors.Producible;

public class ProduceBehaviour implements Behaviour {
    Producible producer;

    public ProduceBehaviour(Producible producer)
    {
        this.producer = producer;
    }

    @Override
    public Action getAction(Actor actor, GameMap map) {
        if(!producer.canProduce(map))
        {
            return null;
        }
        return new ProduceAction(producer);
    }
}
