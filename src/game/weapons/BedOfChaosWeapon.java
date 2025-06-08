package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * The weapon used by the Bed of Chaos for its attacks.
 * Has a 75% chance to hit and deals base damage plus any tree bonus.
 */
public class BedOfChaosWeapon implements Weapon {
    private final int baseDamage;
    private final int treeBonus;

    /**
     * Constructor.
     *
     * @param baseDamage the base damage of the attack
     * @param treeBonus the bonus damage from the tree
     */
    public BedOfChaosWeapon(int baseDamage, int treeBonus) {
        this.baseDamage = baseDamage;
        this.treeBonus = treeBonus;
    }

    /**
     * Performs the attack.
     * Has a 75% chance to hit and deals base damage plus tree bonus.
     *
     * @param attacker the actor performing the attack
     * @param target the actor being attacked
     * @param map the map containing the actors
     * @return a description of what happened
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        target.hurt(baseDamage + treeBonus);
        return String.format("%s swipes %s for %d damage", attacker, target, baseDamage + treeBonus);
    }
} 