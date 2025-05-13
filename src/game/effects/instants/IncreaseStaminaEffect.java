package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class IncreaseStaminaEffect implements InstantEffect {
    private final int stamina;
    public IncreaseStaminaEffect(int stamina) {
        this.stamina = stamina;
    };

    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, stamina);
    };
}