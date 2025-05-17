package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

/**
 * A produce condition that allows production if the current location,
 * or any adjacent location or actor, is blessed.
 */
public class BlessedProduceCondition implements ProduceCondition{

    /**
     * Determines whether the producer can produce based on the presence of a
     * blessed ground or actor in the current or adjacent locations.
     *
     * @param producer the actor attempting to produce
     * @param map      the game map where the actor is located
     * @return true if the current ground, adjacent ground, or nearby actor has the BLESSED status
     */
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
