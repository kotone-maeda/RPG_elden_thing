package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class TeleportAction extends Action {
    private Location targetLocation;

    public TeleportAction(Location targetLocation){
        this.targetLocation = targetLocation;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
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
        if(spawnLocation == null){
            return actor + " could not teleport";
        }
        map.removeActor(actor);
        spawnLocation.addActor(actor);
        return actor + " teleported to " + spawnLocation;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + targetLocation;
    }
}
