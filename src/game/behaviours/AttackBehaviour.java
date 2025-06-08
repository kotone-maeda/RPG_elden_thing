package game.behaviours;

import java.util.Random;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

import game.actions.AttackAction;
import game.actors.GameCapabilities;
import game.actors.bedofchaos.BedOfChaos;
import game.actors.bedofchaos.TreePart;

/**
 * Behaviour that causes the boss to attack any adjacent player.
 * If a Player is found in an adjacent cell:
 * <ul>
 *   <li>damage = 25 + tree attack bonus,</li>
 *   <li>75% chance to hit.</li>
 * </ul>
 * Identifies the boss via BED_OF_CHAOS capability.
 *
 * @author Jun Li
 */
public class AttackBehaviour implements Behaviour {
    /**
     * Checks the four adjacent locations for a player.
     *
     * @param actor the acting BedOfChaos instance
     * @param map   the GameMap containing the actor
     * @return an AttackAction if a hit occurs, null to allow other behaviours
     */

    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!actor.hasCapability(GameCapabilities.BED_OF_CHAOS)) {
            return null;
        }
        BedOfChaos boss = (BedOfChaos) actor;
        Location here = map.locationOf(boss);

        for (Exit exit : here.getExits()) {
            Actor target = exit.getDestination().getActor();
            if (target != null && target.hasCapability(GameCapabilities.PLAYER)) {
                TreePart root = boss.getRootPart();
                int bonus = (root == null ? 0 : root.getAttackBonus());
                int totalDamage = 25 + bonus;

                Random rng = boss.getRng();
                if (rng.nextDouble() <= 0.75) {
                    Weapon w = new Weapon() {
                        @Override
                        public String attack(Actor attacker, Actor defender, GameMap m) {
                            defender.hurt(totalDamage);
                            return String.format("%s swipes %s for %d damage", attacker, defender, totalDamage);
                        }
                    };
                    return new AttackAction(target, "", w);
                }
                return null;
            }
        }
        return null;
    }
}
