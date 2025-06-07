package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An Action that teleports an actor to a target location.
 *
 * @author Maeda Kotone
 */
public class TeleportAction extends Action {
    private Location targetLocation;
    private Teleporter teleporter;

    /**
     * Constructor.
     *
     * @param teleporter      the strategy used to determine teleport destination
     * @param targetLocation  the intended target location for teleportation
     */
    public TeleportAction(Teleporter teleporter, Location targetLocation){
        this.teleporter = teleporter;
        this.targetLocation = targetLocation;
    }

    /**
     * Execute the teleport action.
     * @param actor The actor performing the teleport.
     * @param map The map the actor is on.
     * @return a description of the outcome of the teleportation
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location spawnLocation = teleporter.teleport(actor, map, targetLocation);
        if(spawnLocation == null){
            return actor + " could not teleport";
        }
        return actor + " teleported to " + spawnLocation;
    }

    /**
     * Returns a description of this action for the menu.
     * @param actor The actor performing the action.
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + targetLocation;
    }
}
