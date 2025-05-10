// File: game/actions/ConsumeAction.java
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Generic action for consuming any {@link Consumable} item.
 *
 * @author Jun Li
 */
public class ConsumeAction extends Action {

    private final Consumable consumable;

    /**
     * @param consumable the item that will be consumed
     */
    public ConsumeAction(Consumable consumable) {
        this.consumable = consumable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return consumable.consume(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s consumes %s", actor, consumable);
    }
}
