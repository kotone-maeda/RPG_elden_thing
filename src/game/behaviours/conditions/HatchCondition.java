package game.behaviours.conditions;

public interface HatchCondition {
    /**
     * @param turnsOnGround  how many ticks the egg has sat
     * @return               true exactly when it should hatch
     */
    boolean isValid(int turnsOnGround);
}
