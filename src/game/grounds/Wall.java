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
 * A class representing a wall that cannot be entered by any actor.
 * @author Riordan D. Alfredo
 */
public class Wall extends Ground implements Breakable {

    /** The damage dealt when breaking the wall */
    private static final int BREAK_DAMAGE = 5;

    /**
     * Constructor for the Wall.
     * Initializes the wall with its display character and name.
     */
    public Wall() {
        super('#', "Wall");
    }

    /**
     * Determines if an actor can enter this wall.
     * Walls cannot be entered by any actor.
     * @param actor the Actor trying to enter
     * @return false, as no actor can enter a wall
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

    /**
     * Called when this wall is broken.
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
        location.setGround(new Floor());
        return String.format("%s breaks the wall and takes %d damage. Stone is dropped.", breaker, BREAK_DAMAGE);
    }

    /**
     * Returns a collection of actions that can be performed on the wall.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the wall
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
