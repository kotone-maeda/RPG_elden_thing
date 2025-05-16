package game.actions;

/**
 * A generic turn‐based condition.
 * Implementations decide whether an integer counter satisfies some rule.
 */
public interface Condition {
    /**
     * @param count  the current turn‐counter
     * @return       true if the condition is met
     */
    boolean test(int count);
}
