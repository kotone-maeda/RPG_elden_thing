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
public class WoodSword extends WeaponItem implements Sellable {

    /** The damage dealt by the WoodSword */
    private static final int DAMAGE = 20;
    /** The hit rate of the WoodSword */
    private static final int HIT_RATE = 50;
    /** The verb used when attacking with the WoodSword */
    private static final String VERB = "slashes";
    /** The price of the wooden sword when it is sold */
    private static final int WOOD_SWORD_PRICE = 5;

    /**
     * Constructor for the WoodSword.
     * Initializes the weapon with its name, display character, damage, verb, and hit rate.
     *
     * @author Brian Wu
     * Modified by: Adrian Budiyuwono
     */
    public WoodSword() {
        super("Wood Sword", 'L', DAMAGE, VERB, HIT_RATE);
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
            actions.add(new SellAction(this, WOOD_SWORD_PRICE));
        }

        return actions;
    }
}
