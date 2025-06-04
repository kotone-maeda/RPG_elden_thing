package game.weapons;

/**
 * Class representing IronSword weapon.
 */
public class IronSword extends WeaponItem{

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
}
