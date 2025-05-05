package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * An abstract class representing a crop in the game.
 */
public abstract class Crop extends Ground {
    /**
     * Constructor for a crop.
     * @param displayChar the character displayed on the map
     * @param name the name of the crop
     */
    public Crop(char displayChar, String name) {
        super(displayChar, name);
    }
}