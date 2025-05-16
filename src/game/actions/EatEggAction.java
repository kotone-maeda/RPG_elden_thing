package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import game.items.Egg;

/**
 * Action that lets the player eat an Egg:
 *  - increases the actor’s maximum HEALTH by 10;
 *  - does not change current HEALTH (but you could adjust that here if desired).
 */
public class EatEggAction extends Action {

    private final Egg egg;
    private static final int HEALTH_BONUS = 10;

    /**
     * @param egg the Egg to eat
     */
    public EatEggAction(Egg egg) {
        this.egg = egg;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        // 1) Remove the egg from inventory
        actor.removeItemFromInventory(egg);

        actor.modifyAttributeMaximum(
                BaseActorAttributes.HEALTH,
                ActorAttributeOperations.INCREASE,
                HEALTH_BONUS
        );

        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format(
                "%s eats the %s, increasing max health by %d",
                actor,
                egg,
                HEALTH_BONUS
        );
    }
}
