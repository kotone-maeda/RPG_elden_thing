package game.actors.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.Behaviour;

import java.util.Random;

/**
 * Causes BedOfChaos to grow and heal on its turn.  Always returns a DoNothingAction.
 * Growth logic:
 *   1. First time (rootPart == null): randomly create Branch or Leaf.
 *   2. Otherwise: call rootPart.grow(rng), then 50% chance to attach a new child.
 *      If rootPart.canHaveChildren() is false (it’s a Leaf), create a virtual Branch root.
 *   3. Sum all leaves’ healAmount() and heal boss (capped at MAX_HP).
 *   4. Print “Bed of Chaos (newHP/MAX_HP)” and “HEALED: +X” if HM > 0.
 */
public class GrowBehaviour implements Behaviour {

    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!(actor instanceof BedOfChaos)) {
            return null;
        }
        BedOfChaos boss = (BedOfChaos) actor;
        Random rng = boss.rng;
        Display display = new Display();

        display.println(String.format("Bed of Chaos (%d/%d) is growing...", boss.hitPoints, BedOfChaos.MAX_HP));

        if (boss.rootPart == null) {
            if (rng.nextBoolean()) {
                boss.rootPart = new Branch();
            } else {
                boss.rootPart = new Leaf();
            }
            display.println("it grows a " + boss.rootPart.getGrowType() + "...");
        }
        else {
            boss.rootPart.grow(rng);

            if (rng.nextBoolean()) {
                TreePart newChild = (rng.nextBoolean() ? (TreePart) new Branch() : (TreePart) new Leaf());
                if (boss.rootPart.canHaveChildren()) {
                    boss.rootPart.addChild(newChild);
                    display.println("it grows a " + newChild.getGrowType() + "...");
                } else {

                    Branch virtRoot = new Branch();
                    virtRoot.addChild(boss.rootPart);
                    virtRoot.addChild(newChild);
                    boss.rootPart = virtRoot;
                    display.println("it grows a Branch...");
                    display.println("it grows a " + newChild.getGrowType() + "...");
                }
            }
        }

        int totalHeal = computeTotalHeal(boss.rootPart);
        int beforeHP = boss.hitPoints;
        boss.hitPoints = Math.min(boss.hitPoints + totalHeal, BedOfChaos.MAX_HP);

        if (totalHeal > 0) {
            display.println(String.format("Bed of Chaos (%d/%d)", boss.hitPoints, BedOfChaos.MAX_HP));
            int healedAmt = boss.hitPoints - beforeHP;
            display.println(String.format("HEALED: +%d", healedAmt));
        }

        return new DoNothingAction();
    }

    /**
     * Recursively sum healAmount() of all leaves in the subtree.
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
}
