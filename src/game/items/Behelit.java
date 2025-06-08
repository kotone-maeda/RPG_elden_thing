package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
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

        location.addItem(new Wood());
        return String.format("%s breaks the Behelit and goes berserk for %d turns!", breaker, BERSERK_DURATION);
    }

    /**
     * Returns a collection of actions that can be performed on the Behelit.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param owner the Actor that might be performing an action
     * @param map the game map
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        System.out.println("[TEST] Behelit allowableActions(Actor, GameMap) called for: " + owner);
        ActionList actions = new ActionList();
        actions.add(new game.actions.BreakAction(this, "INVENTORY (Actor, GameMap)"));
        return actions;
    }

    @Override
    public ActionList allowableActions(edu.monash.fit2099.engine.positions.Location location) {
        ActionList actions = super.allowableActions(location);
        edu.monash.fit2099.engine.actors.Actor actor = location.getActor();
        if (actor != null && actor.hasCapability(game.Ability.CAN_BREAK)) {
            actions.add(new game.actions.BreakAction(this, location.toString()));
        }
        return actions;
    }
}