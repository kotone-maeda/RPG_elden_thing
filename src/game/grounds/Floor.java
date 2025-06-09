package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.BreakAction;
import game.actions.Breakable;
import game.items.Stone;

/**
 * A class that represents the floor inside a building.
 * @author Riordan D. Alfredo
 */
public class Floor extends Ground implements Breakable {
    /** The damage dealt when breaking the floor */
    private static final int BREAK_DAMAGE = 3;

    /**
     * Constructor for a floor tile.
     */
    public Floor() {
        super('_', "Floor");
    }

    /**
     * Called when this floor is broken.
     * Damages the breaker and drops stone.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);
        breaker.hurt(BREAK_DAMAGE);
        location.addItem(new Stone());
        location.setGround(new Soil());
        return String.format("%s breaks the floor and takes %d damage. Stone is dropped.", breaker, BREAK_DAMAGE);
    }

    /**
     * Returns a collection of actions that can be performed on the floor.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the floor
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
