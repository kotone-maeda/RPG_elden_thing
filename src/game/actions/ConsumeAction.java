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

    private Actor target = null;
    private int healAmount = 0;
    private int runesAmount = 0;

    /**
     * @param target the actor that will be consumed
     * @param healAmount the amount of health to be healed
     * @param runesAmount the amount of runes to be added
     */
    public ConsumeAction(Actor target, int healAmount, int runesAmount) {
        this.target = target;
        this.healAmount = healAmount;
        this.runesAmount = runesAmount;
    }

    public ConsumeAction(Egg egg) {
        super();
        this.target = target;
        this.healAmount = healAmount;
        this.runesAmount = runesAmount;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        // Heal the actor
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healAmount);

        // Add runes
        if (actor instanceof Player) {
            ((Player) actor).addRunes(runesAmount);
        }

        // Remove the consumed actor from the map
        Location targetLocation = map.locationOf(target);
        map.removeActor(target);

        return String.format("%s consumes %s and heals %d HP and gains %d runes",
                actor, target, healAmount, runesAmount);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s consumes %s", actor, target);
    }
}
