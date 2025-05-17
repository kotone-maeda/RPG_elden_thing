package game.behaviours.conditions;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

public class CursedHatchCondition implements HatchCondition{

    /**
     * Check if there are any cursed entities (like Blight) in the surroundings
     * @param location
     * @param turnsOnGround
     * @return
     */
    @Override
    public boolean isValid(Location location, int turnsOnGround) {
        if(location.getGround().hasCapability(Status.CURSED)){
            return true;
        }
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.getGround().hasCapability(Status.CURSED)) {
                return true;
            }
        }
        return false;
    }
}
