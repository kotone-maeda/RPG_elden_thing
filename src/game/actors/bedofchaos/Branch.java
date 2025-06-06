package game.actors.bedofchaos;

import java.util.Random;

/**
 * A Branch node in the Bed of Chaos tree.
 *
 * - Base attack bonus = 3.
 * - When grow() is called:
 *     1. Print “Branch is growing...”
 *     2. Let existing children grow().
 *     3. With 50% probability, add either a new Branch or a new Leaf as a child,
 *        then print “it grows a Branch...” or “it grows a Leaf...”.
 */
public class Branch extends AbstractTreePart {

    private static final int BRANCH_BONUS = 3;

    @Override
    protected int selfAttackBonus() {
        return BRANCH_BONUS;
    }

    @Override
    public void grow(Random rng) {
        // (1) Print growth message
        System.out.println("Branch is growing...");

        // (2) Let existing children grow
        super.grow(rng);

        // (3) 50% chance to attach a new child
        if (rng.nextBoolean()) {
            TreePart newChild = rng.nextBoolean() ? new Branch() : new Leaf();
            this.addChild(newChild);
            System.out.println("it grows a " + newChild.getGrowType() + "...");
        }
    }

    @Override
    public String getGrowType() {
        return "Branch";
    }
}
