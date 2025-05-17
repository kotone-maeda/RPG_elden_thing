// File: game/actions/ConsumeAction.java
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Player;
import game.items.Egg;

/**
 * Generic action for consuming any {@link Consumable} item.
 *
 * @author Jun Li
 * Modified By: Navjyot Singh
 */
public class ConsumeAction extends Action {

    private Consumable target;

    /**
     * @param target the actor that will be consumed
     */
    public ConsumeAction(Consumable target) {
        this.target = target;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        target.consume(actor, map);

        return String.format("%s consumes %s",
                actor, target);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s consumes %s", actor, target);
    }
}
