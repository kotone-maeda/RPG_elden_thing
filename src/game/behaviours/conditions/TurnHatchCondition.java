package game.behaviours.conditions;

public class TurnHatchCondition implements HatchCondition {
    private final int target;
    public TurnHatchCondition(int target) {
        this.target = target;
    }
    @Override
    public boolean isValid(int turnsOnGround) {
        return turnsOnGround == target;
    }
}