package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * Interface for actors that can be attacked.
 * Implementing this interface indicates that an actor can be targeted by attack actions.
 */
public interface Attackable {
    /**
     * Called when this actor is attacked
     * @param attacker the actor performing the attack
     * @param weapon the weapon used in the attack
     * @param map the game map
     * @return a description of what happened
     */
    String onAttacked(Actor attacker, Weapon weapon, GameMap map);
}