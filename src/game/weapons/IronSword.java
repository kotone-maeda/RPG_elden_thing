package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.SellAction;
import game.actions.Sellable;
import game.utils.GeminiAPI;

/**
 * Class representing IronSword weapon.
 */
public class IronSword extends WeaponItem implements Sellable {

    /** The damage dealt by the IronSword */
    private static final int DAMAGE = 40;
    /** The hit rate of the IronSword */
    private static final int HIT_RATE = 50;
    /** The verb used when attacking with the IronSword */
    private static final String VERB = "slashes";

    /**
     * Constructor for the IronSword.
     * Initializes the weapon with its name, display character, damage, verb, and hit rate.
     *
     * @author Brian Wu
     * Modified by: Adrian Budiyuwono
     */
    public IronSword() {
        super("Iron Sword", 'F', DAMAGE, VERB, HIT_RATE);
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
