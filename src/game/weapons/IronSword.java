package game.weapons;

public class IronSword extends WeaponItem{
    /** The price of the Broadsword in Runes */
//    private final int price;
    /** The damage dealt by the Broadsword */
    private static final int DAMAGE = 40;
    /** The hit rate of the Broadsword */
    private static final int HIT_RATE = 50;
    /** The verb used when attacking with the Broadsword */
    private static final String VERB = "slashes";

    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     */
    public IronSword() {

        super("Iron Sword", 'F', DAMAGE, VERB, HIT_RATE);
    }
}
