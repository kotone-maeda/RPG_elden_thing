package game.behaviours.conditions;

public class TurnHatchCondition implements HatchCondition {
    private final int turn;

    public TurnHatchCondition(int turn) {
        this.turn = turn;
    }

    @Override
    public boolean isValid(int turnsOnGround) {
        return turnsOnGround % turn == 0;
    }
}