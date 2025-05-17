package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;

public class FollowBehaviour implements Behaviour {

    /**
     * Returns a MoveAction to move one step closer to an actor with FOLLOWABLE capability, if possible.
     * If no movement is possible or no FOLLOWABLE actor is found, returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map that actor is currently on
     * @return an Action, or null if no MoveAction is possible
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
     * 
     * @param a the first location
     * @param b the second location
     * @return the number of steps between a and b if you only move in the four cardinal directions.
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }
}