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
 * A class representing the soil in the valley
 * @author Adrian Kristanto
 * @author Brian Wu
 * Edited by Brian Wu to add plantable capability for soil
 */
public class Soil extends Ground implements Breakable {
    /** The amount of health to heal when breaking the soil */
    private static final int BREAK_HEAL = 10;

    /**
     * Constructor for a soil tile.
     */
    public Soil() {
        super('.', "Soil");
        this.addCapability(Ability.PLANTABLE);
    }

    /**
     * Called when this soil is broken.
     * Heals the breaker and drops stone.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);
        breaker.heal(BREAK_HEAL);
        location.addItem(new Stone());
        return String.format("%s breaks the soil and is healed for %d HP. Stone is dropped.", breaker, BREAK_HEAL);
    }

    /**
     * Returns a collection of actions that can be performed on the soil.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the soil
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
