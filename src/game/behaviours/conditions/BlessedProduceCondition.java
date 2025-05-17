package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

public class BlessedProduceCondition implements ProduceCondition{
    @Override
    public boolean isValid(Actor producer, GameMap map) {
        boolean canProduce = false;
        Location myLocation = map.locationOf(producer);
        if(myLocation.getGround().hasCapability(Status.BLESSED))
        {
            canProduce = true;
        }
        for(Exit exit: myLocation.getExits())
        {
            Location destination = exit.getDestination();
            if(destination.getGround().hasCapability(Status.BLESSED))
            {
                canProduce = true;
            }
            if(map.isAnActorAt(destination))
            {
                if(map.getActorAt(destination).hasCapability(Status.BLESSED))
                {
                    canProduce = true;
                }
            }
        }
        return canProduce;
    }
}
