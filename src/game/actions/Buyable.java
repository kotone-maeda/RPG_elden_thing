package game.actions;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Interface for items that can be bought by actors.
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
     * @return a description of what happened
     */
    String buy(Actor actor);
}
