package game.behaviours.conditions;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

/**
 * Represents a condition that determines whether an egg can hatch.
 * The egg can hatch only if the current location or any adjacent location has specified status.
 *
 */
public class SurroundingHatchCondition implements HatchCondition{
    private Status status;

    public SurroundingHatchCondition(Status status){
        this.status = status;
    }

    /**
     * Check if there are any entities that have the specified status in the surroundings
     * @param location  The location where the egg is currently placed.
     * @param turnsOnGround The number of turns the egg has remained on the ground.
     * @return  true if the egg can hatch, false otherwise
     */
    @Override
    public boolean isValid(Location location, int turnsOnGround) {
        boolean isValid = false;
        if(location.getGround().hasCapability(status)){
            isValid = true;
        }
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (destination.getGround().hasCapability(status)) {
                isValid = true;
            }
            if(destination.containsAnActor())
            {
                if(destination.getActor().hasCapability(status))
                {
                    isValid = true;
                }
            }
        }
        return isValid;
    }
}
