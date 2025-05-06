package game.actors;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.Curable;
import game.actions.CureAction;
import game.actions.ProduceAction;
import game.behaviours.ProduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.effects.RotEffect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * A creature that can be cured by the Talisman, causing Inheritrees to grow around it.
 * The Spirit Goat has a rot timer that counts down each turn, and when it reaches zero,
 * the goat will rot and be removed from the map.
 */
public class SpiritGoat extends NPC implements Curable, Attackable, Producible {
    private static final int ROT_TURNS = 10;
    private static final int HIT_POINTS = 50;
    private static final char DISPLAY_CHAR = 'y';
    private final Random random = new Random();
    /** The rot effect that manages the goat's rotting state */
    private final RotEffect rotEffect;
    /** Map of behaviors for this goat, keyed by priority */
    protected Map<Integer, Behaviour> behaviours = new HashMap<>();

    /**
     * Constructor for the Spirit Goat.
     * Initializes the goat with its name, display character, and hit points.
     * Adds the HOSTILE_TO_ENEMY and CURABLE capabilities.
     * Sets up the rot timer and effect.
     */
    public SpiritGoat() {
        super("Spirit Goat", DISPLAY_CHAR, HIT_POINTS);
        this.rotEffect = new RotEffect(ROT_TURNS, this);
        this.addCapability(Status.ROTTING);
        this.addStatusEffect(rotEffect);
        this.addCapability(Ability.CURABLE);
        behaviours.put(999, new WanderBehaviour());

        behaviours.put(998, new ProduceBehaviour(this));
    }

    /**
     * Returns a string representation of the goat
     * @return a string showing the name, health and rot timer
     */
    @Override
    public String toString() {
        return String.format("%s (%d/%d HP) (Rotting: %d/%d turns)", 
            name, getAttribute(BaseActorAttributes.HEALTH), getAttributeMaximum(BaseActorAttributes.HEALTH), 
            rotEffect.getTurnsRemaining(), ROT_TURNS);
    }

    /**
     * Determines what action the Spirit Goat should take on its turn.
     * Checks if the goat is conscious and executes behaviors in priority order.
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map the map containing the Actor
     * @param display the object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Returns a collection of actions that can be performed on the Spirit Goat.
     * @param otherActor the Actor that might be performing an action
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }

        // Add cure action if the other actor has an item with CAN_CURE capability
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_CURE)) {
                Location targetLocation = map.locationOf(this);
                actions.add(new CureAction(this, direction, targetLocation));
            }
        }

        return actions;
    }

    /**
     * Cures the Spirit Goat, resetting its rot timer.
     * @param map the GameMap where the goat is located
     * @param location the Location of the goat
     * @param actor the Actor performing the cure action
     * @return a string describing the result of the cure action
     */
    @Override
    public String cure(GameMap map, Location location, Actor actor) {
        rotEffect.resetTimer();
        return String.format("%s rot timer has been reset to %s turns!", this, ROT_TURNS);
    }

    /**
     * Called when this goat is attacked
     * @param attacker the actor performing the attack
     * @param weapon the weapon used in the attack
     * @param map the game map
     * @return a description of what happened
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
     * Returns true if this spirit goat can produce, false otherwise.
     * @param map   the map the entity is on
     * @return  True if this spirit goat can produce, false otherwise
     */
    @Override
    public boolean canProduce(GameMap map) {
        boolean canProduce = false;
        Location myLocation = map.locationOf(this);
        if(myLocation.getGround().hasCapability(Status.BLESSED))
        {
            canProduce = true;
        }
        for(Exit exit: myLocation.getExits())
        {
            Location destination = exit.getDestination();
            if(destination.getGround().hasCapability(Status.BLESSED))
            {
                canProduce = true;
            }
            if(map.isAnActorAt(destination))
            {
                if(map.getActorAt(destination).hasCapability(Status.BLESSED))
                {
                    canProduce = true;
                }
            }
        }
        return canProduce;
    }

    /**
     * Called when this spirit goat produce its baby.
     * @param map   the map the entity is on
     * @return  The baby produced from this. null if this did not produce any babies.
     */
    @Override
    public GameEntity produce(GameMap map) {
        Location myLocation = map.locationOf(this);
        ArrayList<Location> babyLocations = new ArrayList<>();

        for (Exit exit: myLocation.getExits())
        {
            if(exit.getDestination().canActorEnter(this))
            {
                babyLocations.add(exit.getDestination());
            }
        }

        if(babyLocations.isEmpty()){
            return null;
        }
        Location babyLocation = babyLocations.get(random.nextInt(babyLocations.size()));
        SpiritGoat baby = new SpiritGoat();
        babyLocation.addActor(baby);
        return baby;
    }
}
