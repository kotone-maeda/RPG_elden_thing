// src/game/actors/bedofchaos/AttackBehaviour.java
package game.actors.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.weapons.Weapon;

import game.actions.AttackAction;
import game.actors.GameCapabilities;

/**
 * If a Player is in an adjacent square (Manhattan distance == 1),
 * return an AttackAction; otherwise return null.
 *
 * Player detection is done via hasCapability(GameCapabilities.PLAYER),
 * not via getDisplayChar() or instanceof.
 */
public class AttackBehaviour implements Behaviour {

    @Override
    public Action getAction(Actor actor, GameMap map) {
        // We expect 'actor' to be the BedOfChaos instance
        if (!(actor instanceof BedOfChaos)) {
            return null;
        }
        BedOfChaos boss = (BedOfChaos) actor;

        Location bossLocation = map.locationOf(boss);
        for (Exit exit : bossLocation.getExits()) {
            Location adjacent = exit.getDestination();
            Actor target = adjacent.getActor();
            if (target != null && target.hasCapability(GameCapabilities.PLAYER)) {
                // Compute total damage = 25 + tree attack bonus
                int baseDamage = 25;
                int treeBonus = (boss.rootPart == null ? 0 : boss.rootPart.getAttackBonus());
                int totalDamage = baseDamage + treeBonus;

                // 75% chance to hit
                if (boss.rng.nextDouble() <= 0.75) {
                    Weapon w = new Weapon() {
                        @Override
                        public String attack(Actor attacker, Actor targetActor, GameMap gameMap) {
                            targetActor.hurt(totalDamage);
                            return String.format("%s smacks %s for %d damage", attacker, targetActor, totalDamage);
                        }
                    };
                    // Use empty direction string so AttackAction doesn’t call directionTo()
                    return new AttackAction(target, "", w);
                }
                // Miss = return null so GrowBehaviour can run
                return null;
            }
        }
        // No adjacent player
        return null;
    }
}
