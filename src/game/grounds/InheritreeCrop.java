package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

/**
 * A crop that grows into an Inheritree.
 * The Inheritree Crop heals and restores stamina to surrounding actors each turn.
 */
public class InheritreeCrop extends Crop {
    /** The amount of health to heal per turn */
    private static final int HEAL_AMOUNT = 5;
    /** The amount of stamina to restore per turn */
    private static final int STAMINA_RESTORE = 5;

    /**
     * Constructor for the Inheritree Crop.
     * Initializes the crop with its display character and name.
     */
    public InheritreeCrop() {
        super('t', "Inheritree Crop");

        this.addCapability(Status.BLESSED);
    }

    /**
     * Heals and restores stamina of surrounding actors each turn.
     * @param location the location of this crop
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        
        // Heal and restore stamina for surrounding actors
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor actor = destination.getActor();
                // Heal the actor
                actor.heal(HEAL_AMOUNT);
                // Restore stamina if the actor has stamina
                if (actor.hasAttribute(BaseActorAttributes.STAMINA)) {
                    actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, STAMINA_RESTORE);
                }
            }
        }
    }
}
