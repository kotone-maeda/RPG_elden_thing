package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Buyable;
import game.effects.instants.LoseHealthEffect;

/**
 * A class representing a Katana weapon.
 * 
 * @author Brian Wu
 */
public class Katana extends WeaponItem implements Buyable {
    /** The price of the Katana in Runes */
    private final int price;
    /** The damage dealt by the Katana */
    private static final int DAMAGE = 50;
    /** The hit rate of the Katana */
    private static final int HIT_RATE = 60;
    /** The verb used when attacking with the Katana */
    private static final String VERB = "slashes";

    /**
     * Constructor for the Katana.
     * Initializes the weapon with its name, display character, damage, verb, and hit rate.
     */
    public Katana(int price) {
        super("Katana", 'j', DAMAGE, VERB, HIT_RATE);
        this.price = price;
    }

    /**
     * Get the price of the Katana
     * @return the price in Runes
     */
    @Override
    public int getPrice() {
        return price;
    }

    /**
     * Buy the Katana and add it to the actor's inventory
     * @param actor the actor buying the Katana
     * @return a description of what happened
     */
    @Override
    public String buy(Actor actor, GameMap map, Location location) {
        actor.addItemToInventory(this);
        actor.deductBalance(price);
        new LoseHealthEffect(25).apply(map, location, actor);
        return actor + " bought a " + this;
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        return actions;
    }
}
