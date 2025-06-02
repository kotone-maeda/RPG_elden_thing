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
    private static ArrayList<Location> TARGET_LOCATIONS = new ArrayList<>();
    /**
     * Constructor.
     */
    public TeleportationCircle() {
        super('A', "Teleportation Circle");
        this.addCapability(Status.ACCEPT_TELEPORTS);
    }

    public static void RegisterTargetLocation(Location location){
        TARGET_LOCATIONS.add(location);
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
            for (int i = 0; i< TARGET_LOCATIONS.size(); i++){
                // actor cannot teleport to the location where the actor is at.
                if(!TARGET_LOCATIONS.get(i).equals(location)){
                    if(TARGET_LOCATIONS.get(i).getGround().hasCapability(Status.ACCEPT_TELEPORTS)){
                        actions.add(new TeleportAction(TARGET_LOCATIONS.get(i)));
                    }
                }
            }
        }
        return actions;
    }
}
