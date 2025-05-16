package game.actions;

/**
 * A Condition that is true whenever count % interval == 0 (and count > 0).
 */
public class ModCondition implements Condition {
    private final int interval;

    public ModCondition(int interval) {
        this.interval = interval;
    }

    @Override
    public boolean test(int count) {
        return count > 0 && (count % interval) == 0;
    }
}
