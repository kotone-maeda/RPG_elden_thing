package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.SellAction;
import game.actions.Sellable;

/**
 * Class representing a Wood Sword weapon.
 * A basic weapon made of wood that can be sold to merchants.
 * 
 * @author Brian Wu
 * Modified by: Adrian Budiyuwono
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
     */
    public WoodSword() {
        super("Wood Sword", 'L', DAMAGE, VERB, HIT_RATE);
    }

    /**
     * Sells the Wood Sword from the actor's inventory.
     * 
     * @param actor the actor selling the sword
     * @return a string describing the result of selling the sword
     */
    @Override
    public String sell(Actor actor) {
        actor.removeItemFromInventory(this);
        return actor + " sold " + this;
    }

    /**
     * Returns a list of actions that can be performed on this sword.
     * If the actor has the CAN_SELL capability, adds a SellAction with a fixed price.
     * 
     * @param otherActor the actor that might be performing an action
     * @param location the location of the sword
     * @return a list of actions that can be performed
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);
        
        if (otherActor.hasCapability(Ability.CAN_SELL)) {
            actions.add(new SellAction(this, WOOD_SWORD_PRICE));
        }
        
        return actions;
    }
}
