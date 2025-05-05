package game.items.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing Plant that an actor cannot pick up and drop.
 *
 * @author Maeda Kotone
 */
public abstract class Plant extends Item {
    private Map<Actor, StatusEffect> affectedActors = new HashMap<>();
    /***
     * Constructor.
     * @param name the name of this Plant
     * @param displayChar the character to use to represent this plant if it is on the ground
     */
    public Plant(String name, char displayChar) {
        super(name, displayChar, false);
    }

    /**
     * Inform an Plant on the ground of the passage of time.
     * This method is called once per turn, if the plant rests upon the ground.
     * @param currentLocation The location of the ground on which we lie.
     */
    abstract public void tick(Location currentLocation);

    /**
     * This is usually called when this is planted by an actor.
     *
     * @param actor The actor who plant this plant.
     * @param currentLocation   The location of the ground on which we lie.
     */
    public void plantedByActor(Actor actor, Location currentLocation){};

    /**
     * Function to add new affected actor.
     * @param actor The actor to be affected by this plant.
     * @param statusEffect  The status effect affected by this plant.
     */
    public void addAffectedActor(Actor actor, StatusEffect statusEffect)
    {
        affectedActors.put(actor, statusEffect);
    }

    /**
     * Function to remove new affected actor.
     * @param actor The actor to be affected by this plant.
     */
    public void removeAffectedActor(Actor actor)
    {
        affectedActors.remove(actor);
    }

    /**
     * Function to return actors affected by this plant.
     * @return  actors affected by this plant.
     */
    public Map<Actor, StatusEffect> getAffectedActors() {
        return affectedActors;
    }
}
