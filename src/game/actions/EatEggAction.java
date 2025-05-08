package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import game.items.OmenSheepEgg;

/**
 * An {@link Action} that allows the player to eat an Omen Sheep Egg.
 * <p>
 * When executed, this action:
 * <ul>
 *   <li>Removes the egg item from the actor's inventory,</li>
 *   <li>Restores up to 11 points of current stamina (net +10 relative to start of turn),</li>
 *   <li>Does not modify the actor's maximum stamina.</li>
 * </ul>
 *
 * @author Jun Li
 */
public class EatEggAction extends Action {

    /**
     * The egg item being consumed.
     */
    private final OmenSheepEgg egg;

    /**
     * Constructs an EatEggAction for the given Omen Sheep Egg.
     *
     * @param egg the {@link OmenSheepEgg} to be eaten
     */
    public EatEggAction(OmenSheepEgg egg) {
        this.egg = egg;
    }

    /**
     * Performs the action of eating the egg.
     * <p>
     * Steps:
     * <ol>
     *   <li>Remove the egg from the actor's inventory.</li>
     *   <li>Compute the amount of stamina to restore, which is up to 11 points
     *       but never exceeding the actor's current maximum.</li>
     *   <li>Apply the restoration to the actor's current stamina.</li>
     * </ol>
     *
     * @param actor the {@link Actor} performing this action
     * @param map   the {@link GameMap} in which the actor is located (unused)
     * @return a description string for the game menu
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // 1) Remove the egg from inventory
        actor.removeItemFromInventory(egg);

        // 2) Read current and max stamina
        int current = actor.getAttribute(BaseActorAttributes.STAMINA);
        int max     = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);

        // 3) Compute heal amount: up to 11 but capped by max-current
        int healAmount = Math.min(11, max - current);

        // 4) Apply the heal if any
        if (healAmount > 0) {
            actor.modifyAttribute(
                    BaseActorAttributes.STAMINA,
                    ActorAttributeOperations.INCREASE,
                    healAmount
            );
        }

        return menuDescription(actor);
    }

    /**
     * Returns the menu description for this action.
     *
     * @param actor the {@link Actor} who could select this action
     * @return a formatted string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        int current = actor.getAttribute(BaseActorAttributes.STAMINA);
        int max     = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);
        int restored = Math.min(11, max - current);
        return String.format(
                "%s eats the Omen Sheep Egg (restores %d stamina).",
                actor, restored
        );
    }
}
