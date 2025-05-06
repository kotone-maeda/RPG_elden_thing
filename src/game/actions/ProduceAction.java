package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Producible;

public class ProduceAction extends Action {
    private Producible producer;

    public ProduceAction(Producible producer)
    {
        this.producer = producer;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        GameEntity baby = producer.produce(map);
        if(baby == null)
        {
            return actor + " could not produce.";
        }
        return actor + " produced " + baby;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " produces its production.";
    }
}
