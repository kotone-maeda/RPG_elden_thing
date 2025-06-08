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
 * AttackBehaviour:
 * • If a Player is in an adjacent square, return an AttackAction.
 * • Damage = 25 + tree bonus, 75% hit chance.
 * • Identifies BedOfChaos via BED_OF_CHAOS capability, not instanceof.
 */
public class AttackBehaviour implements Behaviour {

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
