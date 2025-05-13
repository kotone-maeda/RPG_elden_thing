package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Buyable;

/**
 * A class representing a Broadsword weapon.
 */
public class Broadsword extends WeaponItem implements Buyable {
    /** The price of the Broadsword in Runes */
    private final int price;
    /** The damage dealt by the Broadsword */
    private static final int DAMAGE = 30;
    /** The hit rate of the Broadsword */
    private static final int HIT_RATE = 50;
    /** The verb used when attacking with the Broadsword */
    private static final String VERB = "slashes";

    /**
     * Constructor for the Broadsword.
     * Initializes the weapon with its name, display character, damage, verb, and hit rate.
     */
    public Broadsword(int price) {
        super("Broadsword", 'b', DAMAGE, VERB, HIT_RATE);
        this.price = price;
    }

    /**
     * Get the price of the Broadsword
     * @return the price in Runes
     */
    @Override
    public int getPrice() {
        return price;
    }

    /**
     * Buy the Broadsword and add it to the actor's inventory
     * @param actor the actor buying the Broadsword
     * @return a description of what happened
     */
    @Override
    public String buy(Actor actor) {
        actor.addItemToInventory(this);
        actor.deductBalance(price);
        actor.heal(10);
        return actor + " bought a " + this;
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        return actions;
    }
}
