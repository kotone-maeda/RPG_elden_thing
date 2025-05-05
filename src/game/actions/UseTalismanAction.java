package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Curable;

/**
 * Class representing an action to use Talisman.
 * @author Maeda Kotone
 */
public class UseTalismanAction extends Action implements StaminaConsuming {
    /**
     * The Actor that is to be cured.
     */
    private Curable target;

    /**
     * The location where the target at.
     */
    private Location targetLocation;

    /**
     * The direction of incoming cure.
     */
    private String direction;

    /**
     * The damage points when actor execute this action.
     */
    private int damagePoints;

    /**
     * Constructor.
     *
     * @param target    The Actor that is to be cured.
     * @param targetLocation    The location where the target at.
     * @param direction The direction of incoming cure.
     * @param damagePoints  The damage points when actor execute this action.
     */
    public UseTalismanAction(Curable target, Location targetLocation, String direction, int damagePoints)
    {
        this.target = target;
        this.targetLocation = targetLocation;
        this.direction = direction.isEmpty() ? " here": " at " + direction;
        this.damagePoints = damagePoints;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        target.cure(actor, targetLocation);
        damageActor(actor, damagePoints);
        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " uses Talisman for " + target + direction;
    }

    @Override
    public void damageActor(Actor actor, int stamina) {
        if(actor.hasAttribute(BaseActorAttributes.STAMINA))
        {
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, stamina);
        }
    }
}
