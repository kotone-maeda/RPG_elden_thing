package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface for items that can be bought by actors.
 * 
 * @author Brian Wu
 */
public interface Buyable {
    /**
     * Get the price of this buyable item
     * @return the price in currency units
     */
    int getPrice();

    /**
     * Buy this item and add it to the actor's inventory
     * @param actor the actor buying the item
     * @param map the map where the actor is
     * @param location the location where the actor is
     * @return a description of what happened
     */
    String buy(Actor actor, GameMap map, Location location);
}
