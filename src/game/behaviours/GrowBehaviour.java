package game.behaviours;

import java.util.Random;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actors.GameCapabilities;
import game.actors.bedofchaos.BedOfChaos;
import game.actors.bedofchaos.Branch;
import game.actors.bedofchaos.Leaf;
import game.actors.bedofchaos.TreePart;

/**
 * GrowBehaviour:
 * 1. Print “Bed of Chaos (HP/MAX) is growing…”
 * 2. If first turn (rootPart==null), pick Branch/Leaf.
 * 3. Else if rootPart.canHaveChildren(), grow() + maybe addChild().
 *    Otherwise wrap lone Leaf under a virtual Branch.
 * 4. Sum all leaves’ healAmount(), heal boss, and print “HEALED: +X”.
 * 5. Always returns DoNothingAction.
 * Boss detection via BED_OF_CHAOS capability.
 */
public class GrowBehaviour implements Behaviour {

    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!actor.hasCapability(GameCapabilities.BED_OF_CHAOS)) {
            return null;
        }
        BedOfChaos boss = (BedOfChaos) actor;
        Random rng = boss.getRng();
        Display display = new Display();

        display.println(
                String.format("Bed of Chaos (%d/%d) is growing…",
                        boss.getHitPoints(), BedOfChaos.MAX_HP)
        );

        if (boss.getRootPart() == null) {
            TreePart newRoot = rng.nextBoolean() ? new Branch() : new Leaf();
            boss.setRootPart(newRoot);
            display.println("it grows a " + newRoot.getGrowType() + "…");
        }
        else {
            TreePart root = boss.getRootPart();
            if (root.canHaveChildren()) {
                root.grow(rng);
                if (rng.nextBoolean()) {
                    TreePart child = rng.nextBoolean() ? new Branch() : new Leaf();
                    root.addChild(child);
                    display.println("it grows a " + child.getGrowType() + "…");
                }
            }
            else {
                TreePart oldLeaf = root;
                Branch virt = new Branch();
                virt.addChild(oldLeaf);
                TreePart child = rng.nextBoolean() ? new Branch() : new Leaf();
                virt.addChild(child);
                boss.setRootPart(virt);
                display.println("it grows a Branch…");
                display.println("it grows a " + child.getGrowType() + "…");
            }
        }

        int totalHeal = computeHeal(boss.getRootPart());
        int before = boss.getHitPoints();
        boss.heal(totalHeal);
        int healed = boss.getHitPoints() - before;
        if (healed > 0) {
            display.println(
                    String.format("Bed of Chaos (%d/%d)",
                            boss.getHitPoints(), BedOfChaos.MAX_HP)
            );
            display.println(String.format("HEALED: +%d", healed));
        }

        return new DoNothingAction();
    }

    /** Depth‐first sum of all leaves’ healAmount(). */
    private int computeHeal(TreePart part) {
        if (part == null) {
            return 0;
        }
        int sum = part.healAmount();
        for (TreePart child : part.getChildren()) {
            sum += computeHeal(child);
        }
        return sum;
    }
}
