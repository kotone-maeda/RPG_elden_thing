package game.behaviours.conditions;


import edu.monash.fit2099.engine.positions.Location;

public class TurnsHatchCondition implements HatchCondition{
    private final int turnsToHatch;

    public TurnsHatchCondition(int turnsToHatch) {
        this.turnsToHatch = turnsToHatch;
    }

    @Override
    public boolean isValid(Location location, int turnsOnGround) {
        return turnsOnGround % turnsToHatch == 0;
    }
}
