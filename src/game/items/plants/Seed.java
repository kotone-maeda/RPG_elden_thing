package game.items.plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing Seed that an actor can pick up and drop.
 *
 * @author Maeda Kotone
 */
public abstract class Seed extends Item {
    private static final char SEED_CHAR = '*';
    private int damagePointWhenPlanted;

    /***
     * Constructor.
     *  @param name the name of this seed.
     */
    public Seed(String name, int damagePointWhenPlanted) {
        super(name, Seed.SEED_CHAR, true);
        this.damagePointWhenPlanted = damagePointWhenPlanted;
    }

    @Override
    public abstract ActionList allowableActions(Location location);

    /**
     * Function to get plant from this seed.
     * @param planter   The actor to plant.
     * @param location  The location to plant.
     * @return  The plant.
     */
    public abstract Plant getPlant(Actor planter, Location location);

    /**
     * Function that returns the damage point when plant action executed.
     * @return  The damage point when planted.
     */
    public int getDamagePointWhenPlanted() {
        return damagePointWhenPlanted;
    }
}
