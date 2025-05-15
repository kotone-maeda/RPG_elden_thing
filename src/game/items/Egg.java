package game.items;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Consumable;
import game.actions.ConsumeAction;


/**
 * Class representing Egg.
 *
 * @author Jun Li
 * Modified By: Maeda Kotone
 */
public abstract class Egg extends Item implements Consumable {

    /**
     * @param name             display name (e.g. "Omen Sheep Egg")
     */
    public Egg(String name) {
        super(name, '0', true);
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
        return "";
    }
}
