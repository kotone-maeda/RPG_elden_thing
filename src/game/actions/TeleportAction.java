package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class TeleportAction extends Action {
    private Location targetLocation;
    private Teleporter teleporter;

    public TeleportAction(Teleporter teleporter, Location targetLocation){
        this.teleporter = teleporter;
        this.targetLocation = targetLocation;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        Location spawnLocation = teleporter.teleport(actor, map, targetLocation);
        if(spawnLocation == null){
            return actor + " could not teleport";
        }
        return actor + " teleported to " + spawnLocation;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + targetLocation;
    }
}
