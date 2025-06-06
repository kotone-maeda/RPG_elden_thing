package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import game.actions.Sellable;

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
        return actor + "sold" + this;
    }
}
