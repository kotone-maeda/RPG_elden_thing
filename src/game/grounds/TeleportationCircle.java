package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Status;
import game.actions.TeleportAction;

import java.util.ArrayList;

public class TeleportationCircle extends Ground {
    private static ArrayList<Location> CIRCLES = new ArrayList<>();
    /**
     * Constructor.
     *
     * @param name
     */
    public TeleportationCircle(String name, Location location) {
        super('A', name);
        CIRCLES.add(location);
        this.addCapability(Status.ACCEPT_TELEPORTS);
    }

    /**
     * Returns a collection of actions that can be performed on the Teleportation Circle.
     * @param actor the Actor that might be performing an action
     * @param location the Location of the blight
     * @param direction String representing the direction of the actor
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        if(actor != null && actor.hasCapability(Ability.TELEPORTABLE)){
            for (int i=0; i<CIRCLES.size(); i++){
                // actor cannot teleport to the location where the actor is at.
                if(!CIRCLES.get(i).equals(location)){
                    if(CIRCLES.get(i).getGround().hasCapability(Status.ACCEPT_TELEPORTS)){
                        actions.add(new TeleportAction(CIRCLES.get(i)));
                    }
                }
            }
        }
        return actions;
    }
}
