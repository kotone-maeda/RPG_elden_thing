package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An instant effect that adds stamina points to an actor.
 */
public class AddStaminaEffect implements InstantEffect {
    private final int stamina;

    /**
     * Constructor.
     * @param stamina the amount of stamina points to add
     */
    public AddStaminaEffect(int stamina) {
        this.stamina = stamina;
    }

    /**
     * Apply the stamina boost to the actor.
     * @param map the map where the effect is being applied
     * @param location the location where the effect is being applied
     * @param actor the actor to apply the effect to
     */
    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, stamina);
    }
}