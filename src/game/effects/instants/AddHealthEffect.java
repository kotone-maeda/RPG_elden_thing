package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An instant effect that adds health points to an actor.
 */
public class AddHealthEffect implements InstantEffect {
    /** The amount of health points to add */
    private final int health;

    /**
     * Constructor.
     * @param health the amount of health points to add
     */
    public AddHealthEffect(int health) {
        this.health = health;
    }

    /**
     * Apply the health boost to the actor.
     * @param map the map where the effect is being applied
     * @param location the location where the effect is being applied
     * @param actor the actor to apply the effect to
     */
    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, health);
    }
}