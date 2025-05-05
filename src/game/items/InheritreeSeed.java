package game.items;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.grounds.Crop;
import game.grounds.InheritreeCrop;
import game.grounds.Soil;

/**
 * A seed that grows into an Inheritree crop.
 * When planted, it cures surrounding curable grounds by converting them to soil.
 */
public class InheritreeSeed extends Seed {
    /** The stamina cost to plant this seed */
    private static final int STAMINA_COST = 25;

    /**
     * Constructor for the Inheritree Seed.
     * Initializes the seed with its name and display character.
     */
    public InheritreeSeed() {
        super("Inheritree Seed", STAMINA_COST);
    }

    /**
     * Creates a new Inheritree crop.
     * @return a new InheritreeCrop instance
     */
    @Override
    protected Crop createCrop() {
        return new InheritreeCrop();
    }

    /**
     * Called when the seed is planted.
     * Cures surrounding curable grounds by converting them to soil.
     * @param location the location where the seed is planted
     */
    @Override
    protected void onPlant(Location location) {
        // Check all surrounding locations using exits
        for (Exit exit : location.getExits()) {
            Location surroundingLocation = exit.getDestination();
            Ground ground = surroundingLocation.getGround();
            
            if (ground.hasCapability(Ability.CURABLE)) {
                surroundingLocation.setGround(new Soil());
            }
        }
    }
}
