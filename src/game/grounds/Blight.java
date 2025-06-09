package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Status;
import game.actions.BreakAction;
import game.actions.Curable;
import game.actions.CureAction;
import game.actions.Breakable;
import game.items.Wood;

/**
 * A class representing a blight covering the ground of the valley.
 * @author Adrian Kristanto
 * @author Brian Wu
 * Edited by Brian Wu to add curing logic.
 */
public class Blight extends Ground implements Curable, Breakable {
    /** The stamina cost to cure this blight */
    private static final int CURE_STAMINA_COST = 50;
    /** The damage dealt when breaking the blight */
    private static final int BREAK_DAMAGE = 10;

    /**
     * Constructor for the Blight ground type.
     * Initializes the blight with its display character and name.
     * Adds the CURABLE capability.
     */
    public Blight() {
        super('x', "Blight");
        this.addCapability(Ability.CURABLE);
        this.addCapability(Status.CURSED);
    }

    /**
     * Cures the blight, replacing it with Soil.
     * Consumes stamina from the actor if they have the stamina attribute.
     * @param map the GameMap where the blight is located
     * @param location the Location of the blight
     * @param actor the Actor performing the cure action
     * @return a string describing the result of the cure action
     */
    @Override
    public String cure(GameMap map, Location location, Actor actor) {
        if (actor != null && actor.hasAttribute(BaseActorAttributes.STAMINA)) {
            // Consume stamina
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, CURE_STAMINA_COST);
        }
        location.setGround(new Soil());
        return String.format("The %s has been cured and replaced with Soil", this);
    }

    /**
     * Called when this blight is broken.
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
        return String.format("%s breaks the blight and takes %d damage. Wood is dropped.", breaker, BREAK_DAMAGE);
    }

    /**
     * Returns a collection of actions that can be performed on the blight.
     * Adds a cure action if the actor has an item with CAN_CURE capability and enough stamina.
     * Adds a break action if the actor has CAN_BREAK capability.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the blight
     * @param direction String representing the direction of the actor
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);

        // Add cure action if the actor has an item with CAN_CURE capability and enough stamina
        if (actor != null && actor.hasAttribute(BaseActorAttributes.STAMINA) &&
                actor.getAttribute(BaseActorAttributes.STAMINA) >= CURE_STAMINA_COST) {
            for (Item item : actor.getItemInventory()) {
                if (item.hasCapability(Ability.CAN_CURE)) {
                    actions.add(new CureAction(this, direction, location));
                }
            }
        }

        // Add break action if the actor has CAN_BREAK capability
        if (actor != null && actor.hasCapability(Ability.CAN_BREAK)) {
            actions.add(new BreakAction(this, direction));
        }

        return actions;
    }
}
