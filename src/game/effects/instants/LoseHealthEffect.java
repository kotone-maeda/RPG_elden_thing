package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class LoseHealthEffect implements InstantEffect {
    private final int health;
    public LoseHealthEffect(int health) {
        this.health = health;
    };

    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, health);
    };
}