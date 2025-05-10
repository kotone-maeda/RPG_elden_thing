
package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Anything that can be eaten (or otherwise consumed) by an Actor.
 * Implementations should remove themselves from inventory/map as needed.
 * @author Jun Li
 */
public interface Consumable {
    /**
     * Consume this item.
     * @param actor The actor who is consuming it.
     * @param map   The map (in case you need to drop/spawn something).
     * @return A description for display.
     */
    String consume(Actor actor, GameMap map);
}
