package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface for entities that can be cured
 */
public interface Curable {
    /**
     * Apply the cure effect to this entity
     * @param map the map the entity is on
     * @param location the location where the cure is being applied
     * @param actor the actor performing the cure
     * @return a description of what happened
     */
    String cure(GameMap map, Location location, Actor actor);
}