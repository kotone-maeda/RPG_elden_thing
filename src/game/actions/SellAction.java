package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An action that allows an actor to sell a sellable item.
 * When executed, the actor receives the sell price in their balance and the item is removed from their inventory.
 * 
 * @author Brian Wu
 */
public class SellAction extends Action {
    private final Sellable sellable;
    private final int sellPrice;

    /**
     * Constructor for the SellAction.
     * 
     * @param sellable the item to be sold
     * @param sellPrice the price at which the item will be sold
     */
    public SellAction(Sellable sellable, int sellPrice) {
        this.sellable = sellable;
        this.sellPrice = sellPrice;
    }

    /**
     * Executes the sell action.
     * Adds the sell price to the actor's balance and removes the item from their inventory.
     * 
     * @param actor the actor performing the sell action
     * @param map the map where the action is being performed
     * @return a string describing the result of the sell action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.addBalance(sellPrice);
        return sellable.sell(actor);
    }

    /**
     * Returns a description of the sell action for the menu.
     * 
     * @param actor the actor performing the sell action
     * @return a string describing the sell action
     */
    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s sells %s for %d Runes", actor, sellable, sellPrice);
    }
}
