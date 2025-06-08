package game.actors.bedofchaos;

import java.util.List;
import java.util.Random;

/**
 * Interface representing a part of the Bed of Chaos tree (either a Branch or a Leaf).
 *
 * - getAttackBonus(): returns this node’s own attack bonus plus all of its descendants' bonuses.
 * - grow(Random): causes this node to “grow” one step (Branch may add children, Leaf does nothing).
 * - healAmount(): returns how much this node heals the boss (Leaf returns positive, Branch returns 0).
 * - addChild(TreePart): attaches a child node; Branch supports this, Leaf does not.
 * - canHaveChildren(): true if this node type supports children (Branch), false otherwise (Leaf).
 * - getChildren(): returns a list of children (empty for Leaf).
 * - getGrowType(): returns a string (“Branch” or “Leaf”) for printing.
 * @author Jun Li
 */
public interface TreePart {

    /**
     * Computes the total attack bonus contributed by this node
     * and all of its descendants recursively.
     *
     * @return the summed attack bonus of this node and its descendants
     */
    int getAttackBonus();

    /**
     * Causes this node to perform one growth step.
     * For Branch: may add a new child Branch or Leaf at random.
     * For Leaf: does nothing.
     */
    void grow(Random rng);

    /** Returns this node’s heal amount (only Leaf returns positive value). */
    int healAmount();

    /**
     * Causes this node to perform one growth step.
     * Branch implementations will first let existing children grow,
     * then may attach a new Branch or Leaf.
     * Leaf implementations do nothing.
     */
    void addChild(TreePart child);

    /**
     * Tests whether this part supports attaching child nodes.
     *
     * @return true if children can be added (Branch), false otherwise (Leaf)
     */
    boolean canHaveChildren();

    /**
     * Returns the list of child nodes.
     * Branch returns its internal children list; Leaf returns an empty list.
     */
    List<TreePart> getChildren();

    /** Returns the type string for printing: “Branch” or “Leaf”. */
    String getGrowType();
}
