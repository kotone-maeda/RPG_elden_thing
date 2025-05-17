package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ProduceAction;
import game.actors.NPC;
import game.behaviours.conditions.ProduceCondition;
import game.items.Egg;

/**
 * Class representing Producing behaviour.
 *
 * @author Maeda Kotone
 */
public class ProduceBehaviour implements Behaviour {
    private Egg egg;
    private NPC baby;
    private ProduceCondition produceCondition;
    private final boolean produceEgg;

    /**
     * Constructor with an egg product.
     *
     * @param egg   The egg to be produced.
     * @param produceCondition  The condition that must be met to produce the egg.
     */
    public ProduceBehaviour(Egg egg, ProduceCondition produceCondition)
    {
        this.egg = egg;
        this.produceCondition = produceCondition;
        produceEgg = true;
    }

    /**
     * Constructor with a baby product.
     *
     * @param baby The baby to be produced.
     * @param produceCondition  The condition that must be met to produce the baby.
     */
    public ProduceBehaviour(NPC baby, ProduceCondition produceCondition)
    {
        this.baby = baby;
        this.produceCondition = produceCondition;
        produceEgg = false;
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
        if(produceEgg){
            return new ProduceAction(egg);
        }
        else{
            return new ProduceAction(baby);
        }
    }
}
