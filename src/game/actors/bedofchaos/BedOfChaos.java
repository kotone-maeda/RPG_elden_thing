package game.actors.bedofchaos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actors.GameCapabilities;
import game.behaviours.AttackBehaviour;
import game.behaviours.GrowBehaviour;

/**
 * The BedOfChaos boss actor.
 * Maintains current HP and a dynamic tree of Branch/Leaf parts.
 * Delegates attack logic to AttackBehaviour and growth logic to GrowBehaviour.
 *
 * @author Jun Li
 */
public class BedOfChaos extends Actor {

    public static final int MAX_HP = 1000;

    private int hitPoints;
    private TreePart rootPart;
    private final Random rng = new Random();

    private final List<Behaviour> behaviours = new ArrayList<>();
    /**
     * Constructs a new BedOfChaos.
     * Tags itself with BED_OF_CHAOS capability and registers behaviours.
     *
     * @param name display name of the boss
     */

    public BedOfChaos(String name) {
        super(name, 'T', MAX_HP);
        // tag as the boss so behaviours can identify us without instanceof
        this.addCapability(GameCapabilities.BED_OF_CHAOS);
        this.hitPoints = MAX_HP;
        this.rootPart = null;
        behaviours.add(new AttackBehaviour());
        behaviours.add(new GrowBehaviour());
    }
    /**
     * Each turn, asks each registered Behaviour for an Action.
     * Returns the first non-null Action, or DoNothingAction if none.
     *
     * @param actions    unused
     * @param lastAction the last action performed
     * @param map        the current GameMap
     * @param display    the Display for printing messages
     * @return the Action to perform this turn, never null
     */

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour b : behaviours) {
            Action a = b.getAction(this, map);
            if (a != null) {
                return a;
            }
        }
        return new DoNothingAction();
    }
    /**
     * Returns a menu description showing the boss’s name, HP, and node count.
     *
     * @param other ignored
     * @return formatted status string
     */

    public String menuDescription(Actor other) {
        return name + " (HP: " + hitPoints + ", Nodes: " + countNodes() + ")";
    }
    /**
     * @return the boss’s random source for all behaviour decisions
     */

    private int countNodes() {
        if (rootPart == null) {
            return 0;
        }
        return 1 + countSubtree(rootPart);
    }
    private int countSubtree(TreePart part) {
        int sum = 0;
        for (TreePart child : part.getChildren()) {
            sum += 1 + countSubtree(child);
        }
        return sum;
    }

    // ─── Public API for behaviours ────────────────────────────────────────

    /** @return the boss’s RNG */
    public Random getRng() {
        return rng;
    }

    /** @return the root of the boss’s tree (may be null) */
    public TreePart getRootPart() {
        return rootPart;
    }
    /**
     * Replaces the root part, used when wrapping a Leaf under a virtual Branch.
     *
     * @param rootPart the new root part
     */

    /** Replace the root (used when wrapping a Leaf under a virtual Branch) */
    public void setRootPart(TreePart rootPart) {
        this.rootPart = rootPart;
    }

    /** @return current hit points */
    public int getHitPoints() {
        return hitPoints;
    }
    /**
     * Heals the boss by up to the specified amount, capping at MAX_HP.
     *
     * @param amount maximum heal amount to apply
     */

    /** Heal up to `amount`, capping at MAX_HP */
    public void heal(int amount) {
        this.hitPoints = Math.min(this.hitPoints + amount, MAX_HP);
    }
}
