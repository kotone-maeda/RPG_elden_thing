package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.SellAction;
import game.actions.Sellable;
import game.utils.GeminiAPI;

/**
 * Class representing a Stone Sword weapon.
 * A basic weapon made of stone that can be sold to merchants.
 * 
 * @author Brian Wu
 * Modified by: Adrian Budiyuwono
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
     */
    public StoneSword() {
        super("Stone Sword", 'R', DAMAGE, VERB, HIT_RATE);
    }

    /**
     * Sells the Stone Sword from the actor's inventory.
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
     * If the actor has the CAN_SELL capability, adds a SellAction with a dynamically determined price.
     * 
     * @param otherActor the actor that might be performing an action
     * @param location the location of the sword
     * @return a list of actions that can be performed
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);
        
        if (otherActor.hasCapability(Ability.CAN_SELL)) {
            // Get a new price each time the SellAction is created
            int currentPrice = GeminiAPI.getItemPrice(this.toString());
            actions.add(new SellAction(this, currentPrice));
        }
        
        return actions;
    }
}
