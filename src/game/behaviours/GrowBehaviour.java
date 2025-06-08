package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.GameCapabilities;
import game.actors.bedofchaos.BedOfChaos;
import game.actors.bedofchaos.Branch;
import game.actors.bedofchaos.Leaf;
import game.actors.bedofchaos.TreePart;
import java.util.Random;

/**
 * Behaviour that causes the boss to grow its tree and heal itself each turn.
 * Growth steps:
 * <ol>
 *   <li>First turn (rootPart == null): create random Branch or Leaf.</li>
 *   <li>Subsequent turns:
 *     <ul>
 *       <li>If rootPart.canHaveChildren(): call grow(), then 50% chance to add a child.</li>
 *       <li>Else: wrap lone Leaf under a virtual Branch.</li>
 *     </ul>
 *   </li>
 *   <li>After growth, sum all leaves' healAmount() and heal the boss (capped).</li>
 * </ol>
 * Always returns DoNothingAction. Boss is detected via BED_OF_CHAOS capability.
 *  @author Jun Li
 */
public class GrowBehaviour implements Behaviour {
    /**
     * Performs one growth turn for the boss.
     *
     * @param actor the acting BedOfChaos instance
     * @param map   the GameMap containing the actor
     * @return a DoNothingAction (growth is not a move or attack)
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!actor.hasCapability(GameCapabilities.BED_OF_CHAOS)) {
            return null;
        }
        BedOfChaos boss = (BedOfChaos) actor;
        Random rng = boss.getRng();
        Display display = new Display();

        display.println(actor.toString() + " is growing…");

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
        int before = actor.getAttribute(BaseActorAttributes.HEALTH);
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, totalHeal);
        int healed = actor.getAttribute(BaseActorAttributes.HEALTH) - before;
        if (healed > 0) {
            display.println(actor.toString());
            display.println(String.format("HEALED: +%d", healed));
        }

        return new DoNothingAction();
    }

    /**
     * Recursively sums healAmount() for this part and all descendants.
     *
     * @param part the root of the subtree to sum
     * @return total heal amount from all leaves
     */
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
