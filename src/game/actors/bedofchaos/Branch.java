package game.actors.bedofchaos;

import java.util.Random;

/**
 * A Branch node in the Bed of Chaos tree.
 * Each branch provides a base attack bonus of 3, and on grow()
 * has a 50% chance to attach a new Branch or Leaf child.
 *
 * @author Jun Li
 */
public class Branch extends AbstractTreePart {

    private static final int BRANCH_BONUS = 3;

    /** track how deep we are in recursive grow() calls */
    private static int indentLevel = 0;

    @Override
    protected int selfAttackBonus() {
        return BRANCH_BONUS;
    }

    @Override
    public void grow(Random rng) {
        printIndent();
        System.out.println("Branch is growing...");

        indentLevel++;
        super.grow(rng);
        indentLevel--;

        if (rng.nextBoolean()) {
            TreePart newChild = rng.nextBoolean() ? new Branch() : new Leaf();
            this.addChild(newChild);
            printIndent();
            if (newChild instanceof Branch) {
                System.out.println("it grows a Branch...");
            } else {
                System.out.println("it grows a Leaf...");
            }
        }
    }

    /** helper to print two spaces per indent level */
    private void printIndent() {
        for (int i = 0; i < indentLevel; i++) {
            System.out.print("  ");
        }
    }

    /**
     * Satisfy the TreePart interface:
     * returns the type of growth this node represents.
     */
    @Override
    public String getGrowType() {
        return "Branch";
    }
}
