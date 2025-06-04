package game.weapons;

/**
 * Class representing StoneSword weapon.
 */
public class WoodSword extends WeaponItem{
    /** The price of the Broadsword in Runes */
//    private final int price;
    /** The damage dealt by the Broadsword */
    private static final int DAMAGE = 20;
    /** The hit rate of the Broadsword */
    private static final int HIT_RATE = 50;
    /** The verb used when attacking with the Broadsword */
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
}
