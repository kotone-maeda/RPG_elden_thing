package game.items;

import java.util.function.Supplier;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;

import game.actions.Condition;
import game.actions.Consumable;
import game.actions.EatEggAction;

/**
 * A fully‐generic egg:
 *  • waits exactly N turns (via a Condition) before hatching,
 *    spawning a new Actor from a Supplier,
 *  • can be picked up, and when in inventory offers an EatEggAction
 *    which restores configured stamina.
 */
public class Egg extends Item implements Consumable {

    private int groundTurns = 0;
    private final Supplier<? extends Actor> spawner;
    private final Condition hatchCondition;
    private final int staminaRestored;

    /**
     * @param name            display name, e.g. "Omen Sheep Egg"
     * @param displayChar     map‐character, e.g. '0'
     * @param spawner         supplier of the baby Actor to hatch
     * @param hatchCondition  test(groundTurns)==true exactly when to hatch
     * @param staminaRestored how many stamina points eating restores
     */
    public Egg(String name,
               char displayChar,
               Supplier<? extends Actor> spawner,
               Condition hatchCondition,
               int staminaRestored) {
        super(name, displayChar, true);
        this.spawner          = spawner;
        this.hatchCondition   = hatchCondition;
        this.staminaRestored  = staminaRestored;
    }

    /**
     * Called each turn the egg is on the ground.
     * Increments a counter, and only when that counter is exactly
     * the target (e.g. 3) does it remove itself and spawn its baby.
     */
    @Override
    public void tick(Location location) {
        groundTurns++;
        if (!hatchCondition.test(groundTurns)) {
            return;
        }

        location.removeItem(this);
        Actor baby = spawner.get();

        for (Exit exit : location.getExits()) {
            Location dest = exit.getDestination();
            if (!dest.containsAnActor() && dest.getGround().canActorEnter(baby)) {
                dest.addActor(baby);
                return;
            }
        }
        // fallback: hatch right here
        if (!location.containsAnActor() && location.getGround().canActorEnter(baby)) {
            location.addActor(baby);
        }
    }

    /** Keep default PickUpAction on ground. */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /** In inventory, offer an EatEggAction on this egg. */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new EatEggAction(this));
        return actions;
    }

    /**
     * Eat the egg: remove from inventory and restore up to
     * the configured staminaRestored amount.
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
