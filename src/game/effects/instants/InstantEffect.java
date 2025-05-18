package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface for effects that are applied instantly to an actor.
 * These effects are applied once and then removed, unlike status effects which persist over time.
 * 
 * @author Brian Wu
 */
public interface InstantEffect {
    /**
     * Apply this instant effect to an actor.
     * @param map the map where the effect is being applied
     * @param location the location where the effect is being applied
     * @param actor the actor to apply the effect to
     */
    void apply(GameMap map, Location location, Actor actor);
}
