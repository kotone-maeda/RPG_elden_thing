package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Buyable;
import game.effects.instants.AddHealthEffect;

/**
 * A class representing a Broadsword weapon.
 * 
 * @author Brian Wu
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
     * @param map the map where the actor is
     * @param location the location where the actor is
     * @return a description of what happened
     */
    @Override
    public String buy(Actor actor, GameMap map, Location location) {
        actor.addItemToInventory(this);
        actor.deductBalance(price);
        new AddHealthEffect(10).apply(map, location, actor);
        return actor + " bought a " + this;
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        return actions;
    }
}
