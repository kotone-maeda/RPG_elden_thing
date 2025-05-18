package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An instant effect that increases an actor's maximum stamina points.
 * 
 * @author Brian Wu
 */
public class MaxStaminaEffect implements InstantEffect {
    private final int stamina;

    /**
     * Constructor.
     * @param stamina the amount to increase the maximum stamina points by
     * 
     */
    public MaxStaminaEffect(int stamina) {
        this.stamina = stamina;
    }

    /**
     * Apply the maximum stamina increase to the actor.
     * Preserves the actor's current stamina percentage after increasing the maximum.
     * @param map the map where the effect is being applied
     * @param location the location where the effect is being applied
     * @param actor the actor to apply the effect to
     */
    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        // Get current stamina
        int currentStamina = actor.getAttribute(BaseActorAttributes.STAMINA);

        actor.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, stamina);

        // Restore current health to what it was before
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.UPDATE, currentStamina);
    }
}