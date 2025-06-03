package game.actors.bedofchaos;

import java.util.Random;

/**
 * Branch node:
 *  - Base attack bonus = 3
 *  - grow(...) first lets existing children grow, then with 50% chance attaches a new Branch or Leaf
 */
public class Branch extends AbstractTreePart {

    private static final int BRANCH_BONUS = 3;

    @Override
    protected int selfAttackBonus() {
        return BRANCH_BONUS;
    }

    @Override
    public void grow(Random rng) {
        System.out.println("Branch is growing...");

        super.grow(rng);

        if (rng.nextBoolean()) {
            TreePart newChild = rng.nextBoolean() ? new Branch() : new Leaf();
            this.addChild(newChild);
            if (newChild instanceof Branch) {
                System.out.println("it grows a Branch...");
            } else {
                System.out.println("it grows a Leaf...");
            }
        }
    }
}
