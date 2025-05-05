package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

/**
 * A status effect that checks an actor's health each turn
 */
public class HealthEffect extends StatusEffect {
    /**
     * Constructor for the health checker
     */
    public HealthEffect() {
        super("Health Check");
    }

    /**
     * Called each turn to check the actor's health
     * If health is less than or equal to zero, the actor is set to unconscious
     * @param location the location of the actor
     * @param actor the actor to check
     */
    @Override
    public void tick(Location location, Actor actor) {
        if (actor.getAttribute(BaseActorAttributes.HEALTH) <= 0) {
            actor.removeCapability(Status.ALIVE);
            actor.unconscious(location.map());
            actor.removeStatusEffect(this);
        }
    }
}