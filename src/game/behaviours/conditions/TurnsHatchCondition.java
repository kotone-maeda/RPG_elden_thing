package game.behaviours.conditions;


import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents a condition that determines whether an egg can hatch.
 * The egg can hatch only if the number of turns on ground is more than turnsToHatch.
 */
public class TurnsHatchCondition implements HatchCondition{
    private final int turnsToHatch;

    /**
     * Constructor.
     * @param turnsToHatch  The number of turns on ground to hatch the egg.
     */
    public TurnsHatchCondition(int turnsToHatch) {
        this.turnsToHatch = turnsToHatch;
    }

    /**
     * Checks if the egg meets the condition to hatch.
     *
     * @param location  The location where the egg is currently placed.
     * @param turnsOnGround The number of turns the egg has remained on the ground.
     * @return  true if the egg can hatch, false otherwise
     */
    @Override
    public boolean isValid(Location location, int turnsOnGround) {
        return turnsOnGround > turnsToHatch;
    }
}
