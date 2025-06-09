package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.BreakAction;
import game.actions.Breakable;
import game.items.Wood;

/**
 * A crop that grows into a Bloodrose
 */
public class BloodroseCrop extends Crop implements Breakable {
    /** The amount of damage to deal per turn */
    private static final int DAMAGE = 10;
    /** The damage dealt when breaking the crop */
    private static final int BREAK_DAMAGE = 15;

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

    /**
     * Called when this crop is broken.
     * Damages the breaker and drops wood.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);
        breaker.hurt(BREAK_DAMAGE);
        location.addItem(new Wood());
        location.setGround(new Soil());
        return String.format("%s breaks the bloodrose crop and takes %d damage. Wood is dropped.", breaker, BREAK_DAMAGE);
    }

    /**
     * Returns a collection of actions that can be performed on the crop.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the crop
     * @param direction String representing the direction of the actor
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);

        // Add break action if the actor has CAN_BREAK capability
        if (actor != null && actor.hasCapability(Ability.CAN_BREAK)) {
            actions.add(new BreakAction(this, direction));
        }

        return actions;
    }
}
