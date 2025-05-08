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
import game.items.OmenSheepEgg;

/**
 * Represents an Omen Sheep in the game.
 * <p>
 * An Omen Sheep:
 * <ul>
 *   <li>Rots away after a fixed number of turns,</li>
 *   <li>Can be cured by a Talisman to grow Inheritrees around it,</li>
 *   <li>Lays an Omen Sheep Egg every seven turns, which may hatch into a new Omen Sheep.</li>
 * </ul>
 * Implements {@link Curable} to support cure actions and {@link Attackable} for combat.
 * </p>
 *
 * @author Jun Li
 */
public class OmenSheep extends NPC implements Curable, Attackable {

    private static final int ROT_TURNS = 15;
    private static final int HIT_POINTS = 75;
    private static final char DISPLAY_CHAR = 'm';

    /** Manages the countdown until this sheep rots away. */
    private final RotEffect rotEffect;

    /** Counts turns to determine when to lay the next egg. */
    private int eggCounter = 0;

    /**
     * Constructs a new Omen Sheep with predefined hit points and rot behavior.
     * Adds the ROTTING status effect and registers its wander behaviour.
     */
    public OmenSheep() {
        super("Omen Sheep", DISPLAY_CHAR, HIT_POINTS);
        this.rotEffect = new RotEffect(ROT_TURNS, this);
        this.addCapability(Status.ROTTING);
        this.addStatusEffect(rotEffect);
        this.addCapability(Ability.CURABLE);
        behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Returns a string representation including current health and remaining rot turns.
     *
     * @return formatted status string for display
     */
    @Override
    public String toString() {
        return String.format(
                "%s (%d/%d HP) (Rotting: %d/%d turns)",
                name,
                getAttribute(BaseActorAttributes.HEALTH),
                getAttributeMaximum(BaseActorAttributes.HEALTH),
                rotEffect.getTurnsRemaining(),
                ROT_TURNS
        );
    }

    /**
     * Determines the action to perform each turn.
     * <ol>
     *   <li>Lays an egg every seven turns,</li>
     *   <li>Then delegates to the superclass for wandering, attacking, curing, etc.</li>
     * </ol>
     *
     * @param actions    possible actions provided by the engine
     * @param lastAction the action performed last turn, may have a follow-up
     * @param map        the game map
     * @param display    display for output messages
     * @return the chosen {@link Action} for this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        eggCounter++;
        if (eggCounter % 7 == 0) {
            Location here = map.locationOf(this);
            here.addItem(new OmenSheepEgg());
        }
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Collects actions available to another actor interacting with this sheep.
     * <ul>
     *   <li>If the other actor is hostile, adds an {@link AttackAction},</li>
     *   <li>If the other actor has a curative item, adds a {@link CureAction}.</li>
     * </ul>
     *
     * @param otherActor the actor considering an action
     * @param direction  direction of the other actor relative to this sheep
     * @param map        the game map
     * @return an {@link ActionList} of valid interactions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_CURE)) {
                Location targetLocation = map.locationOf(this);
                actions.add(new CureAction(this, direction, targetLocation));
            }
        }
        return actions;
    }

    /**
     * Executes a cure, causing InheritreeCrops to grow on adjacent enterable locations.
     *
     * @param map      the game map
     * @param location current location of this sheep
     * @param actor    the actor performing the cure
     * @return description of the cure result
     */
    @Override
    public String cure(GameMap map, Location location, Actor actor) {
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.getGround().canActorEnter(this)) {
                adjacent.setGround(new InheritreeCrop());
            }
        }
        return String.format("%s cures %s, causing Inheritrees to grow around it!", actor, this);
    }

    /**
     * Handles being attacked: applies weapon damage and checks for unconscious state.
     *
     * @param attacker the actor performing the attack
     * @param weapon   the weapon used
     * @param map      the game map
     * @return description of the combat result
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
