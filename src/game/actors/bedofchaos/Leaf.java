package game.actors.bedofchaos;

import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A Leaf node in the Bed of Chaos tree.
 * Provides a small attack bonus of 1 and heals the boss by 5
 * each time the tree grows. Does not support child attachment.
 *
 * @author Jun Li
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
