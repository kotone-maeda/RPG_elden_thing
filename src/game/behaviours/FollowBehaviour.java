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
        // Check adjacent locations for actors with FOLLOWABLE capability
        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                if (target.hasCapability(Ability.FOLLOWABLE)) {
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }

        return null;
    }
}