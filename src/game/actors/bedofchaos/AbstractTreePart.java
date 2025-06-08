package game.actors.bedofchaos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Base class for all TreePart implementations that support children (i.e., branches).
 * Provides common logic for:
 * <ul>
 *   <li>recursively accumulating attack bonus,</li>
 *   <li>propagating growth to existing children,</li>
 *   <li>managing a children list.</li>
 * </ul>
 *
 *  @author Jun Li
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
