package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.BloodroseCrop;
import game.grounds.Crop;

/**
 * A seed that grows into a Bloodrose crop.
 * When planted, it damages surrounding actors by 5 HP.
 */
public class BloodroseSeed extends Seed {
    /** The amount of health to sap when planted */
    private static final int HEALTH_SAP = 5;
    /** The stamina cost to plant this seed */
    private static final int STAMINA_COST = 75;

    /**
     * Constructor for the Bloodrose Seed.
     * Initializes the seed with its name and display character.
     */
    public BloodroseSeed() {
        super("Bloodrose Seed", STAMINA_COST);
    }

    /**
     * Creates a new Bloodrose crop.
     * @return a new BloodroseCrop instance
     */
    @Override
    protected Crop createCrop() {
        return new BloodroseCrop();
    }

    /**
     * Called when the seed is planted.
     * Damages surrounding actors by 5 HP.
     * @param location the location where the seed is planted
     */
    @Override
    protected void onPlant(Location location) {
        Actor actor = location.getActor();
        actor.hurt(HEALTH_SAP);
    }
}
