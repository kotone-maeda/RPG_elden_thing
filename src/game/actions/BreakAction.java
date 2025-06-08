package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Breakable;

/**
 * Class representing an action to break a breakable object
 */
public class BreakAction extends Action {

    /**
     * The object that is to be broken
     */
    private Breakable target;

    /**
     * The direction of the break action
     */
    private String direction;

    /**
     * Constructor
     *
     * @param target the object to break
     * @param direction the direction where the break should be performed
     */
    public BreakAction(Breakable target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    /**
     * Perform the Action.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of what happened
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return target.onBroken(actor, map);
    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        // If direction is empty or looks like a location (contains parentheses), show a simpler message
        if (direction == null || direction.isEmpty() || direction.matches(".*\\(.*\\).*")) {
            return String.format("%s breaks %s", actor, target);
        }
        return String.format("%s breaks %s at %s", actor, target, direction);
    }
}