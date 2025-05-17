package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ProduceAction;
import game.behaviours.conditions.ProduceCondition;
import game.items.Egg;

/**
 *
 */
public class ProduceBehaviour implements Behaviour {
    private Egg egg;
    private Actor baby;
    private ProduceCondition produceCondition;
    private boolean produceEgg;

    public ProduceBehaviour(Egg egg, ProduceCondition produceCondition)
    {
        this.egg = egg;
        this.produceCondition = produceCondition;
        produceEgg = true;
    }

    public ProduceBehaviour(Actor baby, ProduceCondition produceCondition)
    {
        this.baby = baby;
        this.produceCondition = produceCondition;
        produceEgg = false;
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
