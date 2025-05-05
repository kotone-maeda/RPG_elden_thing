package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An action to cure a creature or ground using the Talisman
 */
public class CureAction extends Action {
    private final Curable target;
    private final String direction;
    private final Location targetLocation;

    /**
     * Constructor
     * @param target the creature or ground to cure
     * @param direction the direction of the target
     * @param targetLocation the location of the target
     */
    public CureAction(Curable target, String direction, Location targetLocation) {
        this.target = target;
        this.direction = direction;
        this.targetLocation = targetLocation;
    }

    /**
     * Perform the Action.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of what happened (the result of the action being performed) that can be displayed to the user.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return target.cure(map, targetLocation, actor);
    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        if (direction.isEmpty()) {
            return String.format("%s uses the Talisman to cure the %s here", actor, target);
        }
        return String.format("%s uses the Talisman to cure the %s to the %s", actor, target, direction);
    }
}