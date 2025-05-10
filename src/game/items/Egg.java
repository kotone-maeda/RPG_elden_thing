// File: src/game/items/Egg.java
package game.items;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Exit;
import game.actions.ConsumeAction;
import game.actions.Consumable;
import game.actors.OmenSheep;

/**
 * An Egg laid by an Omen Sheep.
 * <ul>
 *   <li>After sitting on the ground for three *complete* turns, it hatches
 *       into a new Omen Sheep in an adjacent free tile (or its own tile);</li>
 *   <li>When carried in an actor’s inventory, can be eaten to restore up to 10 stamina.</li>
 * </ul>
 */
public class Egg extends Item implements Consumable {

    /** How many turns this egg has already sat on the ground. */
    private int groundTurns = 0;

    public Egg() {
        super("Omen Sheep Egg", '0', true);
    }

    /**
     * Called once per map‐tick when this egg remains on the ground.
     * It will increment the counter on the first three calls, and
     * only on the *fourth* call (i.e. after three full turns) will
     * it actually hatch.
     */
    @Override
    public void tick(Location location) {
        if (groundTurns < 3) {
            // Just count the turn; do _not_ hatch yet.
            groundTurns++;
            return;
        }

        // Third full turn has passed; remove and hatch now.
        location.removeItem(this);

        // Try each adjacent exit for an empty spot.
        for (Exit exit : location.getExits()) {
            Location dest = exit.getDestination();
            if (!dest.containsAnActor() && dest.getGround().canActorEnter(new OmenSheep())) {
                dest.addActor(new OmenSheep());
                return;
            }
        }
        // If no adjacent spot free, hatch right here (if possible).
        if (!location.containsAnActor() && location.getGround().canActorEnter(new OmenSheep())) {
            location.addActor(new OmenSheep());
        }
    }

    /** Keep the default PickUpAction when on the ground. */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /** When in an actor’s inventory, add the eat‐egg action. */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Eat the egg, removing it from inventory and restoring up to 10 stamina.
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
        return String.format("%s eats the egg and restores %d stamina.", actor, restore);
    }
}
