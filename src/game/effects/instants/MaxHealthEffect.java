package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An instant effect that increases an actor's maximum health points.
 * 
 * @author Brian Wu
 */
public class MaxHealthEffect implements InstantEffect {
    private final int health;

    /**
     * Constructor.
     * @param health the amount to increase the maximum health points by
     */
    public MaxHealthEffect(int health) {
        this.health = health;
    }

    /**
     * Apply the maximum health increase to the actor.
     * Preserves the actor's current health percentage after increasing the maximum.
     * @param map the map where the effect is being applied
     * @param location the location where the effect is being applied
     * @param actor the actor to apply the effect to
     */
    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        // Get current health
        int currentHealth = actor.getAttribute(BaseActorAttributes.HEALTH);

        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, health);

        // Restore current health to what it was before
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, currentHealth);
    }
}
