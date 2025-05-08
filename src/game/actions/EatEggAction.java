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
 * increases maximum health by 10 and restores current health by 10.
 */
public class EatEggAction extends Action {

    private final OmenSheepEgg egg;

    public EatEggAction(OmenSheepEgg egg) {
        this.egg = egg;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory(egg);
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 10);
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 10);
        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s eats the Omen Sheep Egg, increasing max health by 10.", actor);
    }
}
