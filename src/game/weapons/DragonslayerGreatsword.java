package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Buyable;

/**
 * A class representing a DragonslayerGreatsword weapon.
 */
public class DragonslayerGreatsword extends WeaponItem implements Buyable {
    /** The price of the DragonslayerGreatsword in Runes */
    private final int price;
    /** The damage dealt by the DragonslayerGreatsword */
    private static final int DAMAGE = 70;
    /** The hit rate of the DragonslayerGreatsword */
    private static final int HIT_RATE = 75;
    /** The verb used when attacking with the DragonslayerGreatsword */
    private static final String VERB = "slashes";

    /**
     * Constructor for the DragonslayerGreatsword.
     * Initializes the weapon with its name, display character, damage, verb, and hit rate.
     */
    public DragonslayerGreatsword(int price) {
        super("Dragonslayer Greatsword", 'D', DAMAGE, VERB, HIT_RATE);
        this.price = price;
    }

    /**
     * Get the price of the DragonslayerGreatsword
     * @return the price in Runes
     */
    @Override
    public int getPrice() {
        return price;
    }

    /**
     * Buy the DragonslayerGreatsword and add it to the actor's inventory
     * @param actor the actor buying the DragonslayerGreatsword
     * @return a description of what happened
     */
    @Override
    public String buy(Actor actor) {
        actor.addItemToInventory(this);
        actor.deductBalance(price);
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 15);
        return actor + " bought a " + this;
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        return actions;
    }
}
