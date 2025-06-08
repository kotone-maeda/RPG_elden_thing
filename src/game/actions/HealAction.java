package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;

/**
 * An action that heals an actor by a specified amount.
 */
public class HealAction extends Action {
    private final int healAmount;

    /**
     * Constructor.
     *
     * @param healAmount the amount to heal
     */
    public HealAction(int healAmount) {
        this.healAmount = healAmount;
    }

    /**
     * Execute the heal action.
     *
     * @param actor The actor performing the action
     * @param map The map the actor is on
     * @return a description of what happened
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        int before = actor.getAttribute(BaseActorAttributes.HEALTH);
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healAmount);
        return actor.toString() + " is healed";
    }

    /**
     * Returns a description of this action for the menu.
     *
     * @param actor The actor performing the action
     * @return a description of this action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor.toString() + " heals";
    }
} 