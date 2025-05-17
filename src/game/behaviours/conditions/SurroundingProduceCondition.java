package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

/**
 * A produce condition that allows production if the current location,
 * or any adjacent location or actor has the specified status.
 */
public class SurroundingProduceCondition implements ProduceCondition{
    private Status status;

    public SurroundingProduceCondition(Status status){
        this.status = status;
    }

    /**
     * Determines whether the producer can produce based on whether the specified status
     * is present on the current ground, adjacent grounds, or adjacent actors.
     *
     * @param producer the actor attempting to produce
     * @param map      the game map where the actor is located
     * @return true if the current ground, adjacent ground, or nearby actor has the specified status
     */
    @Override
    public boolean isValid(Actor producer, GameMap map) {
        boolean isValid = false;
        Location myLocation = map.locationOf(producer);
        if(myLocation.getGround().hasCapability(status))
        {
            isValid = true;
        }
        for(Exit exit: myLocation.getExits())
        {
            Location destination = exit.getDestination();
            if(destination.getGround().hasCapability(status))
            {
                isValid = true;
            }
            if(map.isAnActorAt(destination))
            {
                if(map.getActorAt(destination).hasCapability(status))
                {
                    isValid = true;
                }
            }
        }
        return isValid;
    }
}
