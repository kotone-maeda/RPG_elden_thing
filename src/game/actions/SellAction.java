package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class SellAction extends Action {
    private final Sellable sellable;
    private final int sellPrice;

    public SellAction(Sellable sellable, int sellPrice) {
        this.sellable = sellable;
        this.sellPrice = sellPrice;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.deductBalance(sellPrice);
        return sellable.sell(actor);
        // Note MAKE NPC HAVE CAN_SELL ABILITY THEN CHECK FOR THAT WHEN ADDING SELLACTION IN THE SWORDS
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s sells %s for %d Runes", actor, sellable, sellPrice);
    }
}
