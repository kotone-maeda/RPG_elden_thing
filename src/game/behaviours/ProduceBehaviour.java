package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ProduceAction;
import game.actions.Producible;
import game.behaviours.conditions.ProduceCondition;

/**
 * Class representing Producing behaviour.
 *
 * @author Maeda Kotone
 */
public class ProduceBehaviour implements Behaviour {
    private Producible producible;
    private ProduceCondition produceCondition;

    /**
     * Constructor with an egg product.
     *
     * @param produceCondition  The condition that must be met to produce the egg.
     */
    public ProduceBehaviour(Producible producible, ProduceCondition produceCondition)
    {
        this.producible = producible;
        this.produceCondition = produceCondition;
    }

    /**
     * Returns a ProduceAction (to produce an egg or a baby) if the condition is met.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return a new ProduceAction if the condition is valid, null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if(!produceCondition.isValid(actor, map))
        {
            return null;
        }
        return new ProduceAction(producible);
    }
}
