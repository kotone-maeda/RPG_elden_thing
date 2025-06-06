package game.actors.bedofchaos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

import game.actions.AttackAction;
import game.actors.GameCapabilities;

/**
 * BedOfChaos boss implementation:
 *
 * - Initial HP = 1000, it does not move or follow the player.
 * - If a Player is at Manhattan distance = 1, it attacks:
 *     Attack damage = 25 + tree’s total attack bonus, with 75% accuracy.
 *   (Uses an anonymous Weapon with totalDamage baked in.)
 *
 * - Otherwise, it grows:
 *   1. If rootPart is null, randomly instantiate a new Branch or new Leaf as the root.
 *   2. Else: call rootPart.grow(rng), then with 50% chance add a new child.
 *      If rootPart.canHaveChildren() is false (i.e. it’s a Leaf), create
 *      a virtual Branch root, attach old leaf + new child under it, then set
 *      that virtual Branch as rootPart.
 *   3. After growth, recursively sum all leaves’ healAmount() and heal the boss
 *      (capped at MAX_HP).
 *
 * - menuDescription(…) shows boss name, current HP, and total node count.
 * - playTurn only iterates through behaviours: AttackBehaviour first, then GrowBehaviour.
 *   The first non-null return from getAction(...) is executed.
 */
public class BedOfChaos extends Actor {

    private static final int MAX_HP = 1000;
    private int hitPoints;
    private TreePart rootPart;              // The root node (Branch or Leaf), can be null initially.
    private final double baseDamage = 25.0; // Base damage
    private final double hitChance = 0.75;  // 75% hit chance
    private final Random rng = new Random();

    /** List of behaviors in priority order: attack first, then grow. */
    private final List<BossBehaviour> behaviours = new ArrayList<>();

    /**
     * Constructor.
     * @param name the name of this boss
     */
    public BedOfChaos(String name) {
        super(name, 'T', MAX_HP);
        this.hitPoints = MAX_HP;
        this.rootPart = null;
        // Register behaviors in priority order
        behaviours.add(new AttackBehaviour());
        behaviours.add(new GrowBehaviour());
    }

    /**
     * This playTurn only iterates through behaviours in order.
     * The first behavior that returns a non-null Action is executed.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (BossBehaviour behaviour : behaviours) {
            Action a = behaviour.getAction(this, map, display);
            if (a != null) {
                return a;
            }
        }
        // In practice, GrowBehaviour always returns a DoNothingAction.
        return new DoNothingAction();
    }

    /**
     * Called by AttackBehaviour when a Player is adjacent.
     * Calculates totalDamage = baseDamage + treeAttackBonus, applies 75% hit chance.
     * If hit, returns an AttackAction with an anonymous Weapon; otherwise returns null.
     *
     * @param target the Player to attack
     * @return an AttackAction if hit, or null otherwise
     */
    public Action createAttack(Actor target) {
        int bonus = (rootPart == null ? 0 : rootPart.getAttackBonus());
        int totalDamage = (int)(baseDamage + bonus);

        if (rng.nextDouble() <= hitChance) {
            Weapon w = new Weapon() {
                @Override
                public String attack(Actor attacker, Actor targetActor, GameMap gameMap) {
                    targetActor.hurt(totalDamage);
                    return String.format("%s swipes %s for %d damage", attacker, targetActor, totalDamage);
                }
            };
            return new AttackAction(target, "", w);
        }
        // Missed attack – return null so GrowBehaviour can run
        return null;
    }

    /**
     * Called by GrowBehaviour to perform one growth step:
     * 1) Print “Bed of Chaos (HP/Max) is growing...”
     * 2) If rootPart is null, randomly create a Branch or Leaf, print “it grows a X...”
     * 3) Else, let rootPart.grow(rng), then 50% chance to add one new child:
     *    • If rootPart.canHaveChildren(), add child directly.
     *    • Otherwise (rootPart is a Leaf), create a virtual Branch root, attach old leaf + new child,
     *      then set that new Branch as rootPart. Print messages accordingly.
     * 4) Sum all leaves’ healAmount(), heal boss (capped), and if healed, print:
     *      “Bed of Chaos (newHP/MaxHP)”
     *      “HEALED: +X”
     * 5) Return DoNothingAction (growth itself is not a movement or attack).
     *
     * @param display the Display for printing messages
     * @return a DoNothingAction
     */
    public Action performGrow(Display display) {
        // (1) Growing message
        display.println(String.format("Bed of Chaos (%d/%d) is growing...", hitPoints, MAX_HP));

        // (2) First growth: rootPart is null
        if (rootPart == null) {
            if (rng.nextBoolean()) {
                rootPart = new Branch();
            } else {
                rootPart = new Leaf();
            }
            display.println("it grows a " + rootPart.getGrowType() + "...");
        }
        // (3) Subsequent growth
        else {
            // First, let existing tree grow
            rootPart.grow(rng);

            // Then 50% chance to add a new child
            if (rng.nextBoolean()) {
                TreePart newChild = rng.nextBoolean() ? new Branch() : new Leaf();
                if (rootPart.canHaveChildren()) {
                    // rootPart is a Branch
                    rootPart.addChild(newChild);
                    display.println("it grows a " + newChild.getGrowType() + "...");
                } else {
                    // rootPart is a Leaf – create a virtual Branch root
                    Branch virtRoot = new Branch();
                    virtRoot.addChild(rootPart); // attach old leaf
                    virtRoot.addChild(newChild); // attach new child
                    rootPart = virtRoot;
                    display.println("it grows a Branch...");
                    display.println("it grows a " + newChild.getGrowType() + "...");
                }
            }
        }

        // (4) Heal from all leaves
        int totalHeal = computeTotalHeal(rootPart);
        int beforeHP = hitPoints;
        hitPoints = Math.min(hitPoints + totalHeal, MAX_HP);

        if (totalHeal > 0) {
            display.println(String.format("Bed of Chaos (%d/%d)", hitPoints, MAX_HP));
            int healedAmt = hitPoints - beforeHP;
            display.println(String.format("HEALED: +%d", healedAmt));
        }

        // (5) Return DoNothingAction to indicate no further action this turn
        return new DoNothingAction();
    }

    /**
     * Recursively sums the healAmount() of all Leaf nodes in the subtree.
     *
     * @param part the current TreePart (may be null)
     * @return total heal amount from all leaves
     */
    private int computeTotalHeal(TreePart part) {
        if (part == null) {
            return 0;
        }
        int sum = part.healAmount();
        for (TreePart child : part.getChildren()) {
            sum += computeTotalHeal(child);
        }
        return sum;
    }

    /**
     * Returns a menu description string: “name (HP: X, Nodes: Y)”.
     * Node count is computed recursively.
     */

    public String menuDescription(Actor other) {
        return name + " (HP: " + hitPoints + ", Nodes: " + countNodes(rootPart) + ")";
    }

    /**
     * Recursively counts this node plus all descendants.
     */
    private int countNodes(TreePart part) {
        if (part == null) {
            return 0;
        }
        int count = 1;
        for (TreePart child : part.getChildren()) {
            count += countNodes(child);
        }
        return count;
    }

    /** Returns the current hit points of the boss. */
    public int getHitPoints() {
        return hitPoints;
    }
}
