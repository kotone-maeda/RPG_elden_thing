package game.actors.bedofchaos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Abstract implementation for "branch" nodes that can have child parts.
 * Maintains a list of children, and recursively accumulates attack bonus
 * from all child parts in getAttackBonus().
 */
public abstract class AbstractTreePart implements TreePart {

    protected List<TreePart> children = new ArrayList<>();

    /**
     * Subclasses must implement this to return the base attack bonus
     * of the current node itself. (Branch returns +3; Leaf does not extend this class.)
     */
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
}
