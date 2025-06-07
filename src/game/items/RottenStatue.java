package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.BreakAction;
import game.actors.Breakable;

/**
 * A rotting statue that can be broken to get iron.
 */
public class RottenStatue extends Item implements Breakable {
    /** The damage dealt when breaking the statue */
    private static final int BREAK_DAMAGE = 20;

    /**
     * Constructor for the RottenStatue.
     */
    public RottenStatue() {
        super("Rotten Statue", 'S', true);
    }

    /**
     * Called when this statue is broken.
     * Damages the breaker and drops iron.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);
        breaker.hurt(BREAK_DAMAGE);
        location.addItem(new Iron());
        return String.format("%s breaks the rotten statue and takes %d damage. Iron is dropped.", breaker, BREAK_DAMAGE);
    }

    /**
     * Returns a collection of actions that can be performed on the statue.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the statue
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