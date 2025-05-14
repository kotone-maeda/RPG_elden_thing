package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class MaxHealthEffect implements InstantEffect {
    private final int health;
    public MaxHealthEffect(int health) {
        this.health = health;
    };

    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        // Get current health
        int currentHealth = actor.getAttribute(BaseActorAttributes.HEALTH);

        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, health);

        // Restore current health to what it was before
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, currentHealth);
    };
}
