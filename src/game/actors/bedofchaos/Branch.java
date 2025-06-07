package game.actors.bedofchaos;

import java.util.Random;

/**
 * Branch node:
 *  - Base attack bonus = 3
 *  - grow(...) first lets existing children grow, then with 50% chance attaches a new Branch or Leaf
 *  - Uses a static indentLevel to visually nest successive grow() calls.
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
        // (1) print with current indent
        printIndent();
        System.out.println("Branch is growing...");

        // (2) recurse: bump indent, grow children, then un-bump
        indentLevel++;
        super.grow(rng);
        indentLevel--;

        // (3) 50% chance to attach a new child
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
