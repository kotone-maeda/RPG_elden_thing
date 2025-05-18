package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.effects.instants.InstantEffect;
import java.util.List;

/**
 * Action for buying items from a vendor.
 * 
 * @author Brian Wu
 */
public class BuyAction extends Action {
    private final Buyable buyable;
    private final List<InstantEffect> instantEffects;

    /**
     * Constructor.
     * @param buyable the item to be bought
     * @param instantEffects list of effects to be applied when buying
     */
    public BuyAction(Buyable buyable, List<InstantEffect> instantEffects) {
        this.buyable = buyable;
        this.instantEffects = instantEffects;
    }

    /**
     * Execute the buy action.
     * Checks if the actor has enough money and adds the item to their inventory.
     * Applies all instant effects in sequence.
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return a description of what happened
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        for (InstantEffect effect : instantEffects) {
            effect.apply(map, actorLocation, actor);
        }
        return buyable.buy(actor, map, actorLocation);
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
