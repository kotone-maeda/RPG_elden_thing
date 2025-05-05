package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import game.Ability;

/**
 * A class representing the soil in the valley
 * @author Adrian Kristanto
 * @author Brian Wu
 * Edited by Brian Wu to add plantable capability for soil
 */
public class Soil extends Ground {
    /**
     * Constructor for a soil tile.
     */
    public Soil() {
        super('.', "Soil");
        this.addCapability(Ability.PLANTABLE);
    }
}
