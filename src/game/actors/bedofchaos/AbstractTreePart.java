package game.actors.bedofchaos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Abstract base class for tree parts that can have children (i.e., Branch).
 * Implements:
 *  - recursive accumulation of attack bonus via getAttackBonus()
 *  - default grow behavior for existing children
 *  - default healAmount() of 0
 *  - child management (addChild, getChildren, canHaveChildren).
 */
public abstract class AbstractTreePart implements TreePart {

    /** List of children (both Branch and Leaf). */
    protected List<TreePart> children = new ArrayList<>();

    /** Returns the base attack bonus of this node itself (Branch = 3). */
    protected abstract int selfAttackBonus();

    @Override
    public int getAttackBonus() {
        int sum = selfAttackBonus();
        for (TreePart child : children) {
            sum += child.getAttackBonus();
        }
        return sum;
    }

    @Override
    public void grow(Random rng) {
        for (TreePart child : new ArrayList<>(children)) {
            child.grow(rng);
        }
    }

    @Override
    public int healAmount() {
        return 0;
    }

    @Override
    public void addChild(TreePart child) {
        children.add(child);
    }

    @Override
    public boolean canHaveChildren() {
        return true;
    }

    @Override
    public List<TreePart> getChildren() {
        return children;
    }
}
