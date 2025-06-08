package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;
import game.actors.bedofchaos.BedOfChaos;
import game.actors.bedofchaos.TreePart;
import game.weapons.BedOfChaosWeapon;
import java.util.Random;

/**
 * Behaviour that causes the boss to attack any adjacent player.
 * If a Player is found in an adjacent cell:
 * <ul>
 *   <li>damage = 25 + tree attack bonus,</li>
 *   <li>75% chance to hit.</li>
 * </ul>
 *
 * @author Jun Li
 */
public class AttackBehaviour implements Behaviour {
    private static final int BASE_DAMAGE = 25;
    private static final double HIT_CHANCE = 0.75;

    /**
     * Checks the four adjacent locations for a player.
     *
     * @param actor the acting BedOfChaos instance
     * @param map   the GameMap containing the actor
     * @return an AttackAction if a hit occurs, null to allow other behaviours
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        BedOfChaos boss = (BedOfChaos) actor;
        Location here = map.locationOf(boss);

        for (Exit exit : here.getExits()) {
            Actor target = exit.getDestination().getActor();
            if (target != null) {
                TreePart root = boss.getRootPart();
                int bonus = (root == null ? 0 : root.getAttackBonus());

                Random rng = boss.getRng();
                if (rng.nextDouble() <= HIT_CHANCE) {
                    Weapon weapon = new BedOfChaosWeapon(BASE_DAMAGE, bonus);
                    return new AttackAction(target, "", weapon);
                }
                return null;
            }
        }
        return null;
    }
}
