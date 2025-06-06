package game.actors.bedofchaos;

import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A Leaf node in the Bed of Chaos tree.
 *
 * - Base attack bonus = 1.
 * - healAmount() returns 5.
 * - grow() does nothing.
 * - canHaveChildren() returns false.
 * - getChildren() returns an empty list.
 */
public class Leaf implements TreePart {

    private static final int LEAF_BONUS = 1;
    private static final int HEAL_VALUE = 5;

    @Override
    public int getAttackBonus() {
        return LEAF_BONUS;
    }

    @Override
    public void grow(Random rng) {
        // Leaf does not expand or add children
    }

    @Override
    public int healAmount() {
        return HEAL_VALUE;
    }

    @Override
    public void addChild(TreePart child) {
        throw new UnsupportedOperationException("Leaf cannot have children.");
    }

    @Override
    public boolean canHaveChildren() {
        return false;
    }

    @Override
    public List<TreePart> getChildren() {
        return Collections.emptyList();
    }

    @Override
    public String getGrowType() {
        return "Leaf";
    }
}
