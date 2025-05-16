package game.items;

import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Consumable;
import game.actions.ConsumeAction;
import game.actors.EggBased;
import game.actors.OmenSheep;

import java.util.HashMap;
import java.util.Map;


/**
 * Class representing Egg.
 *
 * @author Jun Li
 * Modified By: Maeda Kotone
 */
public class Egg extends Item implements Consumable {
    private int turnsOnGround;
    private final int staminaRestored = 10;
    /**
     *
     */
    protected Map<Integer, EggBased> babies = new HashMap<>();

    /**
     * @param name             display name (e.g. "Omen Sheep Egg")
     */
    public Egg(String name) {
        super(name, '0', true);

        // add possible babies
        babies.put(999, new OmenSheep());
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
     * It doesn't matter who lays this eggs.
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

    @Override
    public void tick(Location currentLocation, Actor actor) {
        turnsOnGround = 0;
        for(EggBased baby: babies.values()){
            if(baby.canHatch(currentLocation, turnsOnGround))
            {
                if(baby.hatch(currentLocation))
                {
                    currentLocation.removeItem(this);
                    break;
                }
            }
        }
    }

    @Override
    public void tick(Location currentLocation) {
        turnsOnGround++;
        for(EggBased baby: babies.values()){
            if(baby.canHatch(currentLocation, turnsOnGround))
            {
                if(baby.hatch(currentLocation))
                {
                    break;
                }
            }
        }
    }
}
