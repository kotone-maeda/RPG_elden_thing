package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.BuyAction;
import game.actions.ListenAction;
import game.behaviours.WanderBehaviour;
import game.effects.instants.*;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;
import game.weapons.Katana;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * A merchant NPC that:
 * 1. Wanders around the map
 * 2. Sells weapons to players who can afford them, with special effects:
 *    - Broadsword: Increases max health
 *    - Dragonslayer Greatsword: Spawns a Golden Beetle
 *    - Katana: Spawns an Omen Sheep and provides health/stamina bonuses
 * 3. Can be listened to for monologues about the academy and Glintstone
 * 4. Can be attacked by hostile actors
 *
 * @author Adrian Budiyuwono
 * Modified by Brian Wu
 */
public class Sellen extends NPC implements Attackable, Listenable {
    /** The price of the Broadsword */
    private static final int BROADSWORD_PRICE = 100;
    /** The price of the Dragonslayer Greatsword */
    private static final int DRAGONSLAYER_PRICE = 1500;
    /** The price of the Katana */
    private static final int KATANA_PRICE = 500;

    /** List of monologues about the academy and Glintstone */
    private static final List<String> monologues = Arrays.asList(
            "The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.",
            "You sense it too, don’t you? The Glintstone hums, even now."
    );

    /** Random number generator for selecting monologues */
    private Random randomMonologue = new Random();

    /** The priority for the wander behaviour */
    private static final int WANDER_BEHAVIOUR_PRIORITY = 999;

    /**
     * Constructor for Sellen.
     * Initializes the merchant with its name, display character, and hit points.
     * Sets up basic behaviours (wander) and makes the merchant attackable.
     */
    public Sellen() {
        super("Sellen", 's', 150);
        this.addCapability(Ability.ATTACKABLE);
        this.addCapability(Ability.CAN_SELL);
        behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
    }

    /**
     * Handles what happens when Sellen is attacked.
     * Applies weapon damage and handles unconsciousness if health reaches 0.
     *
     * @param attacker the Actor performing the attack
     * @param weapon the Weapon used in the attack
     * @param map the GameMap containing Sellen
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
     * Returns a collection of actions that can be performed on Sellen.
     * Allows players to:
     * - Listen to Sellen's monologues
     * - Attack if hostile
     * - Buy weapons if they can afford them, each with unique effects:
     *   - Broadsword: +20 max health
     *   - Dragonslayer Greatsword: Spawns a Golden Beetle
     *   - Katana: Spawns an Omen Sheep, +10 health, +20 max stamina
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
            actions.add(new BuyAction(new Broadsword(BROADSWORD_PRICE), List.of(new MaxHealthEffect(20))));
        }
        if (otherActor.getBalance() >= DRAGONSLAYER_PRICE) {
            actions.add(new BuyAction(new DragonslayerGreatsword(DRAGONSLAYER_PRICE), List.of(new SpawnNpcEffect(new GoldenBeetle()))));
        }
        if (otherActor.getBalance() >= KATANA_PRICE) {
            actions.add(new BuyAction(new Katana(KATANA_PRICE), List.of(new SpawnNpcEffect(new OmenSheep()), new AddHealthEffect(10), new MaxStaminaEffect(20))));
        }

        return actions;
    }

    /**
     * Returns a random monologue about the academy or Glintstone.
     *
     * @param actor the Actor listening to Sellen
     * @param location the Location where Sellen is
     * @return a string containing Sellen's monologue
     */
    @Override
    public String sayMonologue(Actor actor, Location location) {
        return monologues.get(randomMonologue.nextInt(monologues.size()));
    }
}
