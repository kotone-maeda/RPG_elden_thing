package game.actors.bedofchaos;

import java.util.Random;

/**
 * Defines methods that tree nodes (Branch or Leaf) must implement:
 */
public interface TreePart {
    /**
     * Returns the sum of this node’s attack bonus plus all of its descendants’ bonuses.
     */
    int getAttackBonus();

    /**
     * Causes this node to “grow” once, potentially attaching child nodes.
     * Growth behavior is decided by the implementing class
     * (Branch may add children to its list; Leaf does nothing).
     */
    void grow(Random rng);

    /**
     * Returns how much this node contributes to the boss’s healing amount
     * (only leaves heal the boss).
     */
    int healAmount();

    /**
     * Attaches a child node under this node.
     * If this node cannot have children (e.g., Leaf), an exception is thrown.
     */
    void addChild(TreePart child);
}
