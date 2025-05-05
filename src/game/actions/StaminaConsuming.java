package game.actions;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * The interface for an action which wastes actor's stamina.
 */
public interface StaminaConsuming {
    /**
     * The function to damage an actor who did an action.
     * @param actor
     * @param stamina
     */
    void damageActor(Actor actor, int stamina);
}
