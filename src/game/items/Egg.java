package game.items;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import game.actions.Consumable;
import game.actions.ConsumeAction;
import game.actions.EggSpawnable;

/**
 * A generic Egg for any creature that implements {@link EggSpawnable}.
 * <ul>
 *   <li>After exactly three full turns on the ground, it hatches by calling
 *       {@link EggSpawnable#hatchIfReady(Location,int)} on its spawner,</li>
 *   <li>When carried, can be eaten to restore up to a configurable amount of stamina.</li>
 * </ul>
 */
public class Egg extends Item implements Consumable {

    /** How many turns this egg has been on the ground. */
    private int groundTurns = 0;

    /** The creature that knows how to hatch us. */
    private final EggSpawnable spawner;

    /** How much stamina is restored when eaten. */
    private final int staminaRestored;

    /**
     * @param name             display name (e.g. "Omen Sheep Egg")
     * @param displayChar      display character (e.g. '0')
     * @param spawner          the {@link EggSpawnable} that will hatch us
     * @param staminaRestored  how many stamina points the eater regains
     */
    public Egg(String name, char displayChar, EggSpawnable spawner, int staminaRestored) {
        super(name, displayChar, true);
        this.spawner = spawner;
        this.staminaRestored = staminaRestored;
    }

    /**
     * Called each turn this egg remains on the ground.
     * Only on the *third* map‐tick does it remove itself and call hatch.
     */
    @Override
    public void tick(Location location) {
        groundTurns++;
        if (groundTurns == 3) {
            // 1) remove the egg
            location.removeItem(this);
            // 2) delegate to the spawner
            spawner.hatchIfReady(location, groundTurns);
        }
    }

    /** Keep the default PickUpAction on the ground. */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /** In inventory, add the eat‐egg action. */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Eat the egg, removing it and restoring up to {@code staminaRestored}.
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        int current = actor.getAttribute(BaseActorAttributes.STAMINA);
        int max     = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);
        int restore = Math.min(staminaRestored, max - current);
        if (restore > 0) {
            actor.modifyAttribute(
                    BaseActorAttributes.STAMINA,
                    ActorAttributeOperations.INCREASE,
                    restore
            );
        }
        return String.format("%s eats the %s and restores %d stamina.",
                actor, this, restore);
    }
}
