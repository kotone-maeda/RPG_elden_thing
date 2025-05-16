package game.actions;

/**
 * A Condition that is true only when count == target.
 */
public class EqualCondition implements Condition {
    private final int target;

    public EqualCondition(int target) {
        this.target = target;
    }

    @Override
    public boolean test(int count) {
        return count == target;
    }
}

