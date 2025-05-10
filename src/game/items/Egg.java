package game.items;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.ActionList;
import game.actions.ConsumeAction;
import game.actions.Consumable;
import game.actions.Hatchable;
import game.actors.OmenSheep;

/**
 * Represents an Omen Sheep Egg.
 * <ul>
 *   <li>Implements {@link Hatchable}: hatches into an {@link OmenSheep} after
 *       three turns on the ground.</li>
 *   <li>Implements {@link Consumable}: can be eaten from an inventory to
 *       restore stamina.</li>
 * </ul>
 *
 * @author Jun Li
 */
public class Egg extends Item implements Hatchable, Consumable {

    /** Number of turns spent on the ground so far. */
    private int groundTurns = 0;

    /**
     * Constructor.
     * The egg is portable (can be picked up).
     */
    public Egg() {
        super("Omen Sheep Egg", '0', true);
    }

    /**
     * Every turn when this item is on the ground, we delegate to
     * {@link #hatchIfReady(Location)} so that hatching logic is centralized.
     */
    @Override
    public void tick(Location currentLocation) {
        hatchIfReady(currentLocation);
    }

    /**
     * Checks whether the egg has been on the ground for 3 turns,
     * and if so, removes it and spawns a new Omen Sheep in the
     * first adjacent empty cell.
     *
     * @param location the {@link Location} containing this egg
     */
    @Override
    public void hatchIfReady(Location location) {
        groundTurns++;
        if (groundTurns < 3) {
            return;
        }
        // remove the egg so it can no longer be picked up or hatch again
        location.removeItem(this);
        // try each neighbour for an empty spot
        for (Exit exit : location.getExits()) {
            Location dest = exit.getDestination();
            if (!dest.containsAnActor()) {
                dest.addActor(new OmenSheep());
                return;
            }
        }
        // if no spot was free, the egg simply vanishes
    }

    /**
     * When on the ground, retains the default pick-up action(s).
     */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /**
     * When carried in an Actor’s inventory, adds {@link ConsumeAction}
     * so the Actor can choose to eat this egg.
     */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * When consumed, removes the egg from the actor’s inventory and
     * restores up to 10 stamina (but never exceeding the actor’s max).
     *
     * @param actor the {@link Actor} eating the egg
     * @param map   the {@link GameMap} (unused here)
     * @return a description for display in the menu
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        int current = actor.getAttribute(BaseActorAttributes.STAMINA);
        int max     = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);
        int restore = Math.min(10, max - current);
        if (restore > 0) {
            actor.modifyAttribute(
                    BaseActorAttributes.STAMINA,
                    ActorAttributeOperations.INCREASE,
                    restore
            );
        }
        return String.format(
                "%s eats the Omen Sheep Egg, restoring %d stamina.",
                actor, restore
        );
    }
}
