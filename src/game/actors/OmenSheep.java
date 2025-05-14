package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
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
import game.behaviours.WanderBehaviour;
import game.effects.RotEffect;
import game.grounds.InheritreeCrop;

/**
 * A creature that can be cured by the Talisman, causing Inheritrees to grow around it.
 * The Omen Sheep has a rot timer that counts down each turn, and when it reaches zero,
 * the sheep will rot and be removed from the map.
 */
public class OmenSheep extends NPC implements Curable, Attackable {
    private static final int ROT_TURNS = 15;
    private static final int HIT_POINTS = 75;
    private static final char DISPLAY_CHAR = 'm';
    /** The rot effect that manages the sheep's rotting state */
    private final RotEffect rotEffect;

    /**
     * Constructor for the Omen Sheep.
     * Initializes the sheep with its name, display character, and hit points.
     * Adds the HOSTILE_TO_ENEMY and CURABLE capabilities.
     * Sets up the rot timer and effect.
     */
    public OmenSheep() {
        super("Omen Sheep", DISPLAY_CHAR, HIT_POINTS);
        this.rotEffect = new RotEffect(ROT_TURNS, this);
        this.addCapability(Status.ROTTING);
        this.addStatusEffect(rotEffect);
        this.addCapability(Ability.CURABLE);
        this.addCapability(Ability.ATTACKABLE);
        behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Returns a string representation of the sheep
     * @return a string showing the name, health and rot timer
     */
    @Override
    public String toString() {
        return String.format("%s (%d/%d HP) (Rotting: %d/%d turns)", 
            name, getAttribute(BaseActorAttributes.HEALTH), getAttributeMaximum(BaseActorAttributes.HEALTH), 
            rotEffect.getTurnsRemaining(), ROT_TURNS);
    }

    /**
     * Determines what action the Omen Sheep should take on its turn.
     * Checks if the sheep is conscious and executes behaviors in priority order.
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map the map containing the Actor
     * @param display the object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Returns a collection of actions that can be performed on the Omen Sheep.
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
     * Cures the Omen Sheep, causing Inheritrees to grow in surrounding tiles.
     * @param map the GameMap where the sheep is located
     * @param location the Location of the sheep
     * @param actor the Actor performing the cure action
     * @return a string describing the result of the cure action
     */
    @Override
    public String cure(GameMap map, Location location, Actor actor) {
        // Grow Inheritrees in all surrounding tiles
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.getGround().canActorEnter(this)) {
                adjacent.setGround(new InheritreeCrop());
            }
        }

        return String.format("%s cures %s, causing Inheritrees to grow around it!", actor, this);
    }

    /**
     * Called when this sheep is attacked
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
}
