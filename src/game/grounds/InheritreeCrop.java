package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Status;
import game.actions.BreakAction;
import game.actions.Breakable;
import game.items.Wood;

/**
 * A crop that grows into an Inheritree.
 * The Inheritree Crop heals and restores stamina to surrounding actors each turn.
 */
public class InheritreeCrop extends Crop implements Breakable {
    /** The amount of health to heal per turn */
    private static final int HEAL_AMOUNT = 5;
    /** The amount of stamina to restore per turn */
    private static final int STAMINA_RESTORE = 5;
    /** The amount of health to heal when broken */
    private static final int BREAK_HEAL = 20;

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

    /**
     * Called when this crop is broken.
     * Heals the breaker and drops wood.
     * @param breaker the actor performing the break action
     * @param map the game map
     * @return a description of what happened
     */
    @Override
    public String onBroken(Actor breaker, GameMap map) {
        Location location = map.locationOf(breaker);
        breaker.heal(BREAK_HEAL);
        location.addItem(new Wood());
        location.setGround(new Soil());
        return String.format("%s breaks the inheritree crop and is healed for %d HP. Wood is dropped.", breaker, BREAK_HEAL);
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
