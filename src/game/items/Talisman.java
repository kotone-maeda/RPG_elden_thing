package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.SellAction;
import game.actions.Sellable;
import game.utils.GeminiAPI;

/**
 * A class representing a Talisman that an actor can pick up and drop.
 * The Talisman has the ability to cure certain entities in the game.
 * @author Adrian Kristanto
 * @author Brian Wu
 * Edited by Brian Wu to add the ability to show this can cure entities.
 */
public class Talisman extends Item implements Sellable {
    /**
     * Constructor for the Talisman.
     * Initializes the talisman with its name, display character, and adds the CAN_CURE capability.
     */
    public Talisman() {
        super("Talisman", 'o', true);
        this.addCapability(Ability.CAN_CURE);
    }

    @Override
    public String sell(Actor actor) {
        actor.removeItemFromInventory(this);
        return actor + " sold " + this;
    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);

        if (otherActor.hasCapability(Ability.CAN_SELL)) {
            // Get a new price each time the SellAction is created
            int currentPrice = GeminiAPI.getItemPrice(this.toString());
            actions.add(new SellAction(this, currentPrice));
        }

        return actions;
    }
}
