package game.items;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Consumable;
import game.actors.OmenSheep;
import game.actions.ConsumeAction;
import edu.monash.fit2099.engine.actions.ActionList;

/**
 * Represents an Omen Sheep Egg in the game world.
 * <p>
 * An Omen Sheep Egg will hatch into a new {@link OmenSheep} after
 * it remains on the ground for three turns. If the egg is picked up
 * by an {@link Actor}, it will not hatch and instead can be eaten
 * via {@link ConsumeAction}, restoring the player's stamina.
 * </p>
 *
 * @author Jun Li
 */
public class Egg extends Item implements Consumable {

    /** Number of turns the egg has spent on the ground. */
    private int groundTurns = 0;

    /**
     * Creates a new Egg item.
     * The egg is portable (can be picked up).
     */
    public Egg() {
        super("Egg", '0', true);
    }

    /**
     * Called each turn when this item is on the ground.
     * <ol>
     *   <li>Increments the ground turn counter.</li>
     *   <li>If the counter reaches 3, attempts to hatch:
     *     <ul>
     *       <li>Removes this egg from the location.</li>
     *       <li>Spawns a new {@link OmenSheep} in the first adjacent
     *           empty cell, if one is available.</li>
     *       <li>If no adjacent cell is free, the egg simply disappears.</li>
     *     </ul>
     *   </li>
     * </ol>
     *
     * @param currentLocation the {@link Location} where this egg is placed
     */
    @Override
    public void tick(Location currentLocation) {
        groundTurns++;
        if (groundTurns < 3) {
            return;  // not yet ready to hatch
        }

        // 1. Remove the egg so it can't be picked up or tick again
        currentLocation.removeItem(this);

        // 2. Try each neighbouring location for an empty spot
        for (Exit exit : currentLocation.getExits()) {
            Location dest = exit.getDestination();
            // only hatch if there's no actor there already
            if (!dest.containsAnActor()) {
                dest.addActor(new OmenSheep());
                return;  // done hatching
            }
        }

        // 3. No free adjacent space found: egg simply disappears.
    }

    /**
     * Returns the list of actions available when this egg is on the ground.
     * By default, this will include the standard pick-up action.
     *
     * @param location the {@link Location} of this egg on the ground
     * @return an {@link ActionList} of allowed ground actions
     */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /**
     * Returns the list of actions available when this egg is in an actor's inventory.
     * Adds {@link ConsumeAction} so the actor may choose to eat the egg.
     *
     * @param actor the {@link Actor} who has this item
     * @param map   the current {@link GameMap}
     * @return an {@link ActionList} including the eat-egg action
     */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

    @Override
    public boolean beConsumed(Actor eater) {
        // 1) Remove the egg from inventory
        eater.removeItemFromInventory(this);

        // 2) Read current and max stamina
        int current = eater.getAttribute(BaseActorAttributes.STAMINA);
        int max     = eater.getAttributeMaximum(BaseActorAttributes.STAMINA);

        // 3) Compute heal amount: up to 10 but capped by max-current
        int healAmount = Math.min(10, max - current);

        // 4) Apply the heal if any
        if (healAmount > 0) {
            eater.modifyAttribute(
                    BaseActorAttributes.STAMINA,
                    ActorAttributeOperations.INCREASE,
                    healAmount
            );
        }
        return true;
    }
}
