package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.Status;
import game.actions.TeleportAction;
import game.actions.Teleporter;

public class TeleportationCircle extends Ground implements Teleporter {
    /**
     * Constructor.
     */
    public TeleportationCircle() {
        super('A', "Teleportation Circle");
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
            for (Location dest : TeleportationRegistry.getDestinations(location)) {
                actions.add(new TeleportAction(this, dest));
            }
        }
        return actions;
    }

    @Override
    public Location teleport(Actor actor, GameMap map, Location targetLocation) {
        Location spawnLocation = null;
        // Check if actor can spawn on the targetLocation
        if(targetLocation.canActorEnter(actor)){
            spawnLocation = targetLocation;
        }else{
            for (Exit exit: targetLocation.getExits()){
                if(exit.getDestination().canActorEnter(actor)){
                    spawnLocation = exit.getDestination();
                    break;
                }
            }
        }
        if(spawnLocation != null){
            map.removeActor(actor);
            spawnLocation.addActor(actor);
        }
        return spawnLocation;
    }
}
