package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Sellable;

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
    public String sell(Actor actor, GameMap map, Location location) {
        actor.removeItemFromInventory(this);
        return actor + "sold" + this;
    }
}
