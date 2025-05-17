package game.behaviours.conditions;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents a condition that determines whether an egg can hatch.
 */
public interface HatchCondition {
    /**
     * Checks if the egg meets the condition to hatch.
     *
     * @param location  The location where the egg is currently placed.
     * @param turnsOnGround The number of turns the egg has remained on the ground.
     * @return  true if the egg can hatch, false otherwise
     */
    boolean isValid(Location location, int turnsOnGround);
}
