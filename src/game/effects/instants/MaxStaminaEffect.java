package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class MaxStaminaEffect implements InstantEffect {
    private final int stamina;
    public MaxStaminaEffect(int stamina) {
        this.stamina = stamina;
    };

    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        // Get current stamina
        int currentStamina = actor.getAttribute(BaseActorAttributes.STAMINA);

        actor.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, stamina);

        // Restore current health to what it was before
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.UPDATE, currentStamina);
    };
}