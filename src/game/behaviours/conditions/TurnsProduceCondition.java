package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Attributes;

public class TurnsProduceCondition implements ProduceCondition{
    private int turnsToProduce;

    public TurnsProduceCondition(int turnsToProduce){
        this.turnsToProduce = turnsToProduce;
    }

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
