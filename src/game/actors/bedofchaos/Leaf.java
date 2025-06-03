package game.actors.bedofchaos;

import java.util.Random;

/**
 * Leaf node:
 *  - Base attack bonus = 1
 *  - grow(...) does not add children; it only provides healing for the boss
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
}
