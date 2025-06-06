package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.SellAction;
import game.actions.Sellable;
import game.utils.GeminiAPI;

/**
 * Class representing StoneSword weapon.
 */
public class StoneSword extends WeaponItem implements Sellable {

    /** The damage dealt by the StoneSword */
    private static final int DAMAGE = 30;
    /** The hit rate of the StoneSword */
    private static final int HIT_RATE = 50;
    /** The verb used when attacking with the StoneSword */
    private static final String VERB = "slashes";
    /** The sell price of the StoneSword, determined by Gemini API */
    private static final int SELL_PRICE = GeminiAPI.getItemPrice("stone sword");

    /**
     * Constructor for the StoneSword.
     * Initializes the weapon with its name, display character, damage, verb, and hit rate.
     *
     * @author Brian Wu
     * Modified by: Adrian Budiyuwono
     */
    public StoneSword() {
        super("Stone Sword", 'R', DAMAGE, VERB, HIT_RATE);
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
            actions.add(new SellAction(this, SELL_PRICE));
        }
        
        return actions;
    }
}
