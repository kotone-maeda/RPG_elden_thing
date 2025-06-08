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
 * BedOfChaos boss.  Holds HP and a tree of parts (Branch/Leaf).
 * Delegates all attack/grow logic to two Behaviours.
 */
public class BedOfChaos extends Actor {

    public static final int MAX_HP = 1000;

    private int hitPoints;
    private TreePart rootPart;
    private final Random rng = new Random();

    private final List<Behaviour> behaviours = new ArrayList<>();

    /** Constructor: tag self, init state, register behaviours. */
    public BedOfChaos(String name) {
        super(name, 'T', MAX_HP);
        // tag as the boss so behaviours can identify us without instanceof
        this.addCapability(GameCapabilities.BED_OF_CHAOS);
        this.hitPoints = MAX_HP;
        this.rootPart = null;
        behaviours.add(new AttackBehaviour());
        behaviours.add(new GrowBehaviour());
    }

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

    public String menuDescription(Actor other) {
        return name + " (HP: " + hitPoints + ", Nodes: " + countNodes() + ")";
    }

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

    /** Replace the root (used when wrapping a Leaf under a virtual Branch) */
    public void setRootPart(TreePart rootPart) {
        this.rootPart = rootPart;
    }

    /** @return current hit points */
    public int getHitPoints() {
        return hitPoints;
    }

    /** Heal up to `amount`, capping at MAX_HP */
    public void heal(int amount) {
        this.hitPoints = Math.min(this.hitPoints + amount, MAX_HP);
    }
}
