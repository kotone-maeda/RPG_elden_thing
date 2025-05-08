// File: game/actions/EatEggAction.java
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import game.items.OmenSheepEgg;

/**
 * Action that lets the player eat an Omen Sheep Egg:
 *  - does NOT change the max stamina (remains at 200)
 *  - restores 11 current stamina (net +10 relative to start of turn)
 */
public class EatEggAction extends Action {

    private final OmenSheepEgg egg;

    public EatEggAction(OmenSheepEgg egg) {
        this.egg = egg;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        // 1) Remove the egg from inventory
        actor.removeItemFromInventory(egg);

        // 2) Read current and max stamina
        int current = actor.getAttribute(BaseActorAttributes.STAMINA);
        int max     = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);

        // 3) Compute heal amount: 11 or whatever fits under max
        int healAmount = Math.min(11, max - current);

        // 4) Apply the heal
        if (healAmount > 0) {
            actor.modifyAttribute(
                    BaseActorAttributes.STAMINA,
                    ActorAttributeOperations.INCREASE,
                    healAmount
            );
        }

        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format(
                "%s eats the Omen Sheep Egg.",
                actor,
                Math.min(11,
                        actor.getAttributeMaximum(BaseActorAttributes.STAMINA)
                                - actor.getAttribute(BaseActorAttributes.STAMINA))
        );
    }
}
