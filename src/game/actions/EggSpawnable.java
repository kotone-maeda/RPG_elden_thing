// File: src/game/actions/EggSpawnable.java
package game.actions;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Anything that can hatch from an Egg.
 */
public interface EggSpawnable {
    /**
     * Called each time an Egg ticks on the ground.
     *
     * @param location    the Location containing the Egg
     * @param groundTurns how many turns the Egg has spent on the ground
     */
    void hatchIfReady(Location location, int groundTurns);
}
