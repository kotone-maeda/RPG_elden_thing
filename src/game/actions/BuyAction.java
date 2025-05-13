package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.effects.instants.InstantEffect;

/**
 * Action for buying items from a vendor.
 */
public class BuyAction extends Action {
    private final Buyable buyable;
    private final InstantEffect instantEffect;

    /**
     * Constructor.
     * @param buyable the item to be bought
     */
    public BuyAction(Buyable buyable, InstantEffect instantEffect) {
        this.buyable = buyable;
        this.instantEffect = instantEffect;
    }

    /**
     * Execute the buy action.
     * Checks if the actor has enough money and adds the item to their inventory.
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return a description of what happened
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        instantEffect.apply(map, actorLocation, actor);
        return buyable.buy(actor);
    }

    /**
     * Returns a description of this action for the menu.
     * @param actor The actor performing the action
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " buys " + buyable + " for " + buyable.getPrice() + " Runes";
    }
}
