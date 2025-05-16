package game.items;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;

import game.behaviours.conditions.HatchCondition;
import game.actions.Consumable;
import game.actions.ConsumeAction;

/**
 * A generic Egg that:
 * 1) waits until hatchCondition.isValid(groundTurns) == true, then hatches
 *    by placing the provided baby Actor into the world;
 * 2) when carried, offers ConsumeAction to restore stamina.
 */
public class Egg extends Item implements Consumable {

    private int groundTurns = 0;
    private final Actor baby;
    private final HatchCondition hatchCondition;
    private final int staminaRestored;

    /**
     * @param name             display name (e.g. "Omen Sheep Egg")
     * @param displayChar      the map character (e.g. '0')
     * @param baby             the Actor instance that will hatch
     * @param hatchCondition   condition under which to hatch (e.g. new TurnHatchCondition(3))
     * @param staminaRestored  how much stamina eating restores
     */
    public Egg(String name,
               char displayChar,
               Actor baby,
               HatchCondition hatchCondition,
               int staminaRestored) {
        super(name, displayChar, true);
        this.baby            = baby;
        this.hatchCondition  = hatchCondition;
        this.staminaRestored = staminaRestored;
    }

    @Override
    public void tick(Location location) {
        groundTurns++;

        if (!hatchCondition.isValid(groundTurns)) {
            return;
        }

        location.removeItem(this);

        for (Exit exit : location.getExits()) {
            Location dest = exit.getDestination();
            if (!dest.containsAnActor() && dest.getGround().canActorEnter(baby)) {
                dest.addActor(baby);
                return;
            }
        }

        if (!location.containsAnActor() && location.getGround().canActorEnter(baby)) {
            location.addActor(baby);
        }
    }

    /** Leave the default PickUpAction on the ground. */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /** In inventory, add the generic ConsumeAction. */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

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
