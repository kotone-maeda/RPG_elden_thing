package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Status;
import game.actions.BreakAction;
import game.actors.Breakable;
import game.actors.Player;
import game.items.Wood;

/**
 * A mysterious face-like red object that can be broken to go berserk.
 */
public class Behelit extends Item implements Breakable {
    /** The duration of the berserk status in turns */
    private static final int BERSERK_DURATION = 5;

    /**
     * Constructor for the Behelit.
     */
    public Behelit() {
        super("Behelit", 'B', true);
    }

    /**
     * Called when this Behelit is broken.
     * Makes the breaker go berserk and drops wood.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);

        // Add berserk status to the breaker
        breaker.addCapability(Status.BERSERK);
        breaker.addCapability(Status.UNCONTROLLABLE);

        // If breaker has CAN_BREAK capability, they can enter berserk state
        if (breaker.hasCapability(Ability.CAN_BREAK)) {
            ((Player) breaker).enterBerserkState();
        }

        location.addItem(new Wood());
        return String.format("%s breaks the Behelit and goes berserk for %d turns!", breaker, BERSERK_DURATION);
    }

    /**
     * Returns a collection of actions that can be performed on the Behelit.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the Behelit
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