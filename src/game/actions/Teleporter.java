package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface for objects that can teleport an {@link Actor} to a target {@link Location}.
 *
 * @author Maeda Kotone
 */
public interface Teleporter {
    /**
     * Teleports the specified {@link Actor} to a valid {@link Location} based on the given target location.
     *
     * @param actor the actor to be teleported
     * @param map the game map the actor is in
     * @param targetLocation the intended destination location
     * @return the location the actor was teleported to, or {@code null} if teleportation failed
     */
    Location teleport(Actor actor, GameMap map, Location targetLocation);
}
