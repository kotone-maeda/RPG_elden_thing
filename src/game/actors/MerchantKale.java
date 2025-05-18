package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.BuyAction;
import game.actions.ListenAction;
import game.behaviours.WanderBehaviour;
import game.effects.instants.AddStaminaEffect;
import game.effects.instants.MaxStaminaEffect;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * A merchant NPC that:
 * 1. Wanders around the map
 * 2. Sells weapons to players who can afford them
 * 3. Can be listened to for monologues that change based on player state
 * 4. Can be attacked by hostile actors
 *
 * @author Adrian Budiyuwono
 * Modified by Brian Wu
 */
public class MerchantKale extends NPC implements Attackable, Listenable {
    /** The price of the Broadsword */
    private static final int BROADSWORD_PRICE = 150;
    /** The price of the Dragonslayer Greatsword */
    private static final int DRAGONSLAYER_PRICE = 1700;
    /** The priority for the wander behaviour */
    private static final int WANDER_BEHAVIOUR_PRIORITY = 999;

    /** List of default monologues the merchant can say */
    private static final List<String> monologues = new ArrayList<>(Arrays.asList(
            "A merchant’s life is a lonely one. But the roads… they whisper secrets to those who listen."
    ));

    /** Random number generator for selecting monologues */
    private Random randomMonologue = new Random();

    /**
     * Constructor for Merchant Kale.
     * Initializes the merchant with its name, display character, and hit points.
     * Sets up basic behaviours (wander) and makes the merchant attackable.
     */
    public MerchantKale() { 
        super("Merchant Kale", 'k', 200);
        this.addCapability(Ability.ATTACKABLE);
        behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
    }

    /**
     * Handles what happens when the merchant is attacked.
     * Applies weapon damage and handles unconsciousness if health reaches 0.
     *
     * @param attacker the Actor performing the attack
     * @param weapon the Weapon used in the attack
     * @param map the GameMap containing the merchant
     * @return a string describing the result of the attack
     */
    @Override
    public String onAttacked(Actor attacker, Weapon weapon, GameMap map) {
        String result = weapon.attack(attacker, this, map);
        if (getAttribute(BaseActorAttributes.HEALTH) <= 0) {
            result += "\n" + unconscious(attacker, map);
        }
        return result;
    }

    /**
     * Returns a collection of actions that can be performed on the merchant.
     * Allows players to:
     * - Listen to the merchant
     * - Attack if hostile
     * - Buy weapons if they can afford them
     *
     * @param otherActor the Actor that might be performing an action
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        actions.add(new ListenAction(this));

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }

        if (otherActor.getBalance() >= BROADSWORD_PRICE) {
            actions.add(new BuyAction(new Broadsword(BROADSWORD_PRICE), List.of(new MaxStaminaEffect(30))));
        }
        if (otherActor.getBalance() >= DRAGONSLAYER_PRICE) {
            actions.add(new BuyAction(new DragonslayerGreatsword(DRAGONSLAYER_PRICE), List.of(new AddStaminaEffect(20))));
        }
        return actions;
    }

    /**
     * Returns a monologue based on the player's current state.
     * Monologues change based on:
     * - Player's balance
     * - Player's inventory
     * - Current location's ground type
     *
     * @param actor the Actor listening to the merchant
     * @param location the Location where the merchant is
     * @return a string containing the merchant's monologue
     */
    @Override
    public String sayMonologue(Actor actor, Location location) {

        // check if surrounding is cursed
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();

            boolean groundIsCursed = adjacent.getGround().hasCapability(Ability.CURABLE);
            boolean actorIsCursed = adjacent.containsAnActor() && adjacent.getActor().hasCapability(Ability.CURABLE);

            if (groundIsCursed || actorIsCursed) {
                monologues.add("Rest by the flame when you can, friend. These lands will wear you thin.");
                break;
            }
        }

        // check if balance is < 500
        if (actor.getBalance() < 500) {
            monologues.add("Ah, hard times, I see. Keep your head low and your blade sharp.");
        }
        // check if inventory is empty
        else if (actor.getItemInventory().isEmpty()){
            monologues.add("Not a scrap to your name? Even a farmer should carry a trinket or two.");
        }
        // choose random monologue from pool
        return monologues.get(randomMonologue.nextInt(monologues.size()));
    }
}
