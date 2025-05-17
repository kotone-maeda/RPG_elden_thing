package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Attributes;

/**
 * A produce condition that allows production based on a turn interval.
 *
 * @author Maeda Kotone
 */
public class TurnsProduceCondition implements ProduceCondition{
    private int turnsToProduce;

    /**
     * Constructor.
     *
     * @param turnsToProduce    the number of turns between allowed productions
     */
    public TurnsProduceCondition(int turnsToProduce){
        this.turnsToProduce = turnsToProduce;
    }

    /**
     * Checks if the producer can produce based on the turn count.
     *
     * @param producer the actor that is attempting to produce something
     * @param map      the current game map where the actor is located
     * @return  true if the producer's turn count is divisible by turnsToProduce, false otherwise
     */
    @Override
    public boolean isValid(Actor producer, GameMap map) {
        boolean canProduce = false;
        if(producer.hasAttribute(Attributes.TURNS)){
            if(producer.getAttribute(Attributes.TURNS) % turnsToProduce == 0){
                canProduce = true;
            }
        }
        return canProduce;
    }
}
