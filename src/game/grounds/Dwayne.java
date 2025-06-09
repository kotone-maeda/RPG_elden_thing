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
 * A rock statue that can be broken to get stone and spawn a bloodrose crop.
 */
public class Dwayne extends Ground implements Breakable {

    /**
     * Constructor for Dwayne.
     */
    public Dwayne() {
        super('D', "Dwayne");
    }

    /**
     * Called when Dwayne is broken.
     * Drops stone and spawns a bloodrose crop.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);
        location.addItem(new Stone());
        location.setGround(new BloodroseCrop());
        return String.format("%s breaks Dwayne. Stone is dropped and a bloodrose crop grows in its place.", breaker);
    }

    /**
     * Returns a collection of actions that can be performed on Dwayne.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of Dwayne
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