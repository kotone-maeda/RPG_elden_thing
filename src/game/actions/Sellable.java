package game.actions;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Interface for items that can be sold by actors.
 * Implementing classes must define how the item is sold and what happens when it is sold.
 * 
 * @author Brian Wu
 */
public interface Sellable {
    /**
     * Sells the item from the actor's inventory.
     * 
     * @param actor the actor selling the item
     * @return a string describing the result of selling the item
     */
    String sell(Actor actor);
}