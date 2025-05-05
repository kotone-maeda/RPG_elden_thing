package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A crop that grows into a Bloodrose
 */
public class BloodroseCrop extends Crop {
    /** The amount of damage to deal per turn */
    private static final int DAMAGE = 10;

    /**
     * Constructor for the crop
     */
    public BloodroseCrop() {
        super('b', "Bloodrose Crop");
    }

    /**
     * Damages surrounding actors
     * @param location the location of this crop
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        
        // Damage surrounding actors
        for (Exit exit : location.getExits()) {
            Actor actor = exit.getDestination().getActor();
            if (actor != null) {
                actor.hurt(DAMAGE);
                // Check if the actor died from the damage
                if (actor.getAttribute(BaseActorAttributes.HEALTH) <= 0) {
                    actor.unconscious(exit.getDestination().map());
                }
            }
        }
    }
}
