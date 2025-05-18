package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;

/**
 * A behaviour that makes an actor follow the closest actor with the FOLLOWABLE capability.
 * The actor will:
 * 1. Search the entire map for actors with the FOLLOWABLE capability
 * 2. Find the closest such actor (excluding itself)
 * 3. Move one step closer to that actor if possible
 * 
 * The distance is calculated using Manhattan distance (sum of x and y differences).
 * If no valid target is found or no movement is possible, returns null.
 *
 * @author Brian Wu
 */
public class FollowBehaviour implements Behaviour {

    /**
     * Returns a MoveAction to move one step closer to an actor with FOLLOWABLE capability, if possible.
     * The method:
     * 1. Searches the entire map for actors with FOLLOWABLE capability
     * 2. Excludes the actor itself from potential targets
     * 3. Finds the closest valid target using Manhattan distance
     * 4. Returns a MoveAction to move one step closer to the target
     * 
     * If no movement is possible or no FOLLOWABLE actor is found, returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map that actor is currently on
     * @return a MoveAction to move closer to the target, or null if no valid move is possible
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(actor);
        Actor target = null;
        Location targetLocation = null;

        // Find the closest actor with FOLLOWABLE capability
        for (int x = 0; x < map.getXRange().max(); x++) {
            for (int y = 0; y < map.getYRange().max(); y++) {
                Location location = map.at(x, y);
                if (location.containsAnActor()) {
                    Actor otherActor = location.getActor();
                    // Don't follow yourself
                    if (otherActor != actor && otherActor.hasCapability(Ability.FOLLOWABLE)) {
                        if (target == null || distance(currentLocation, location) < distance(currentLocation, targetLocation)) {
                            target = otherActor;
                            targetLocation = location;
                        }
                    }
                }
            }
        }

        if (target == null) {
            return null;
        }

        int currentDistance = distance(currentLocation, targetLocation);
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                int newDistance = distance(destination, targetLocation);
                if (newDistance < currentDistance) {
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }

        return null;
    }

    /**
     * Compute the Manhattan distance between two locations.
     * Manhattan distance is the sum of the absolute differences of their coordinates.
     * This represents the minimum number of steps needed to move from one location to another
     * when only moving in the four cardinal directions (no diagonal movement).
     * 
     * @param a the first location
     * @param b the second location
     * @return the number of steps between a and b if you only move in the four cardinal directions
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }
}